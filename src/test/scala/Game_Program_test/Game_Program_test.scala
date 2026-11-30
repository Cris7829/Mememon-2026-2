package cl.uchile.dcc
package Game_Program_test

import munit.FunSuite
import controller.GameController
import Entities.*
import Usable.*
import Actions.*
import Panel.*
import Units_Player_Factories.*
import scala.util.Random


class Game_Program_test extends FunSuite:
  var controller: GameController = GameController()
  var player: Players = Players("Ash")

  var sword: Sword = Sword("Royal Sword", 50, 10, None)
  var knight: Knight = Knight("Arthur", 100, 5, 10, Some(sword))
  var archer: Archer = Archer("Robin", 90, 8, 20)
  var black_mage: Black_Mage = Black_Mage("Merlin", 70, 3, 14, 100)
  var enemy: Enemy = Enemy("Goblin", 100, 5, 20, 15)

  var p1: Panel = Panel(1, 1)
  var p2: Panel = Panel(1, 2)


  override def beforeEach(context: BeforeEach): scala.Unit =
    controller = GameController()
    player = Players("Ash")

    sword = Sword("Royal Sword", 50, 10, None)
    knight = Knight("Arthur", 100, 5, 10, Some(sword))
    archer = Archer("Robin", 90, 8, 20)
    black_mage = Black_Mage("Merlin", 70, 3, 14, 100)
    enemy = Enemy("Goblin", 100, 5, 20, 15)

    p1 = Panel(1, 1)
    p2 = Panel(1, 2)

  def setup_basic_game(): scala.Unit =
    player.add_units(knight)
    controller.add_players(player)
    controller.add_enemies(enemy)

  def start_basic_game(): scala.Unit =
    setup_basic_game()
    controller.Start_Game()



  test("A new controller is empty"):
    assert(controller.get_players_list().isEmpty)
    assert(controller.get_enemies_list().isEmpty)
    assert(controller.get_owners.isEmpty)
    assert(controller.get_panels.isEmpty)
    assert(controller.get_turns_program().get_t_units_list.isEmpty)
    assertEquals(controller.get_last_error, None)

  test("A new controller has no turn and no next turn"):
    assertEquals(controller.get_who_turn, None)
    assertEquals(controller.get_who_next_turn, None)



  test("add_players adds the player and its units to the owners and the turn program"):
    player.add_units(knight)
    player.add_units(archer)
    controller.add_players(player)
    assertEquals(controller.get_players_list().size, 1)
    assertEquals(controller.get_owners(knight), player)
    assertEquals(controller.get_owners(archer), player)
    assert(controller.get_turns_program().get_t_units_list.contains(knight))
    assert(controller.get_turns_program().get_t_units_list.contains(archer))

  test("add_players does nothing if the player is already in the game"):
    controller.add_players(player)
    controller.add_players(player)
    assertEquals(controller.get_players_list().size, 1)

  test("add_units_to_player adds a character to a player that is in the game"):
    controller.add_players(player)
    controller.add_units_to_player(player, knight)
    assertEquals(controller.get_owners(knight), player)
    assert(player.get_List_Units.contains(knight))
    assert(controller.get_turns_program().get_t_units_list.contains(knight))

  test("add_units_to_player does nothing if the player is not in the game"):
    controller.add_units_to_player(player, knight)
    assert(!controller.get_owners.contains(knight))
    assert(!controller.get_turns_program().get_t_units_list.contains(knight))

  test("add_units_to_player does nothing if the character already has an owner"):
    val other = Players("Gary")
    controller.add_players(player)
    controller.add_players(other)
    controller.add_units_to_player(player, knight)
    controller.add_units_to_player(other, knight)
    assertEquals(controller.get_owners(knight), player)
    assert(!other.get_List_Units.contains(knight))

  test("add_enemies adds the enemy to the list and the turn program"):
    controller.add_enemies(enemy)
    assertEquals(controller.get_enemies_list().size, 1)
    assert(controller.get_turns_program().get_t_units_list.contains(enemy))

  test("add_enemies does nothing if the enemy is already in the game"):
    controller.add_enemies(enemy)
    controller.add_enemies(enemy)
    assertEquals(controller.get_enemies_list().size, 1)






  test("add_panel adds a panel only once"):
    controller.add_panel(p1)
    controller.add_panel(p1)
    controller.add_panel(p2)
    assertEquals(controller.get_panels.size, 2)

  test("get_panel_at returns the panel with those coordinates"):
    controller.add_panel(p1)
    controller.add_panel(p2)
    assertEquals(controller.get_panel_at(1, 2), Some(p2))

  test("get_panel_at returns None if there is no panel with those coordinates"):
    controller.add_panel(p1)
    assertEquals(controller.get_panel_at(9, 9), None)


  test("reset_controller_to_base empties players, enemies, owners and turn program"):
    setup_basic_game()
    controller.add_panel(p1)
    controller.Start_Game()
    controller.reset_controller_to_base()
    assert(controller.get_players_list().isEmpty)
    assert(controller.get_enemies_list().isEmpty)
    assert(controller.get_owners.isEmpty)
    assert(controller.get_turns_program().get_t_units_list.isEmpty)
    assertEquals(controller.get_who_turn, None)
    assertEquals(controller.get_who_won, None)
    assert(controller.get_panels.isEmpty)



  test("get_actions returns the possible actions of a unit"):
    assertEquals(controller.get_actions(enemy).map(_.name), List("Attack", "Move"))
    assertEquals(controller.get_actions(knight).size, 4)
    assertEquals(controller.get_actions(black_mage).size, 6)

  test("The unit with the smallest action bar gets the first turn"):
    start_basic_game()
    assertEquals(controller.get_who_turn, Some(knight))


  test("A unit cannot act if it is not its turn"):
    start_basic_game()
    assert(!controller.do_action(enemy, Attack(), knight))
    assert(controller.get_last_error.get.contains("not the turn"))
    assertEquals(knight.get_health, 100)

  test("No unit can act before the game starts"):
    player.add_units(knight)
    controller.add_players(player)
    controller.add_enemies(enemy)
    assert(!controller.do_action(knight, Attack(), enemy))
    assert(controller.get_last_error.isDefined)

  test("If an action throws an exception, the controller catches it and the turn does not change"):
    start_basic_game()
    assert(!controller.do_action(knight, Move(), p2))
    assert(controller.get_last_error.get.contains("cannot move"))
    assertEquals(controller.get_who_turn, Some(knight))

  test("If an action returns false, the turn does not change"):
    start_basic_game()
    assert(!controller.do_action(knight, Attack(), archer))
    assertEquals(controller.get_who_turn, Some(knight))

  test("After a failed action, a successful one clears the last error"):
    start_basic_game()
    controller.do_action(knight, Move(), p2)
    assert(controller.get_last_error.isDefined)
    controller.do_action(knight, Attack(), enemy)
    assertEquals(controller.get_last_error, None)

  test("When the only character is defeated, the enemies win and no unit can act"):
      start_basic_game()
      knight.set_health(0)
      assertEquals(controller.get_who_won, Some(false))
      assert(!controller.do_action(knight, Attack(), enemy))
      assert(!controller.do_action(enemy, Attack(), knight))

  test("A unit defeated by an action is removed from the turn program"):
    start_basic_game()
    enemy.set_health(40)
    assert(controller.do_action(knight, Attack(), enemy))
    assertEquals(enemy.get_health, 0)
    assert(!controller.get_turns_program().get_t_units_list.contains(enemy))
    assertEquals(controller.get_who_turn, Some(knight))
    assertEquals(controller.get_who_won, Some(true))



  test("A successful action ends the turn and gives it to the next unit"):
    start_basic_game()
    assert(controller.do_action(knight, Attack(), enemy))
    assertEquals(enemy.get_health, 55)
    assertEquals(controller.get_who_turn, Some(enemy))
    assertEquals(controller.get_last_error, None)

  test("Turns keep alternating after several actions"):
    start_basic_game()
    assert(controller.do_action(knight, Attack(), enemy))
    assert(controller.do_action(enemy, Attack(), knight))
    assertEquals(knight.get_health, 90)
    assert(controller.get_who_turn.isDefined)


  test("A new controller has no winner"):
    assertEquals(controller.get_who_won, None)

  test("The controller observes the units it adds"):
    player.add_units(knight)
    controller.add_players(player)
    controller.add_enemies(enemy)
    assertEquals(knight.getter_observer(), Some(controller))
    assertEquals(enemy.getter_observer(), Some(controller))

  test("A defeated enemy is removed from the enemies list, the turn program and the panels"):
    val other = Enemy("Orc", 100, 5, 20, 15)
    setup_basic_game()
    controller.add_enemies(other)
    p1.add_units(enemy)
    controller.add_panel(p1)
    controller.Start_Game()
    enemy.set_health(0)
    assert(!controller.get_enemies_list().contains(enemy))
    assert(!controller.get_turns_program().get_t_units_list.contains(enemy))
    assert(!p1.get_units.contains(enemy))
    assertEquals(controller.get_who_won, None)

  test("A defeated character is removed from its player, the owners and the turn program"):
    setup_basic_game()
    controller.add_units_to_player(player, archer)
    controller.Start_Game()
    knight.set_health(0)
    assert(!player.get_List_Units.contains(knight))
    assert(!controller.get_owners.contains(knight))
    assert(!controller.get_turns_program().get_t_units_list.contains(knight))
    assertEquals(controller.get_who_won, None)

  test("The players win when every enemy is defeated"):
    val other = Enemy("Orc", 100, 5, 20, 15)
    setup_basic_game()
    controller.add_enemies(other)
    controller.Start_Game()
    enemy.set_health(0)
    assertEquals(controller.get_who_won, None)
    other.set_health(0)
    assertEquals(controller.get_who_won, Some(true))

  test("The enemies win when every character of every player is defeated"):
    val other_player = Players("Gary")
    val thief = Thieve("Rogue", 80, 5, 12)
    setup_basic_game()
    controller.add_players(other_player)
    controller.add_units_to_player(other_player, thief)
    controller.Start_Game()
    knight.set_health(0)
    assertEquals(controller.get_who_won, None)
    thief.set_health(0)
    assertEquals(controller.get_who_won, Some(false))

  test("After the game ends, no unit can act"):
    start_basic_game()
    enemy.set_health(0)
    assert(!controller.do_action(knight, Attack(), enemy))

  test("After the game ends, nothing can be added to the game"):
    start_basic_game()
    enemy.set_health(0)
    val new_enemy = Enemy("Orc", 100, 5, 20, 15)
    val new_player = Players("Gary")
    controller.add_enemies(new_enemy)
    controller.add_players(new_player)
    controller.add_units_to_player(player, archer)
    controller.add_panel(p1)
    assert(!controller.get_enemies_list().contains(new_enemy))
    assert(!controller.get_players_list().contains(new_player))
    assert(!controller.get_owners.contains(archer))
    assert(!controller.get_panels.contains(p1))
    assert(controller.get_last_error.get.contains("phase"))

  test("After a reset, a new game can be played"):
    start_basic_game()
    enemy.set_health(0)
    controller.reset_controller_to_base()
    val new_enemy = Enemy("Orc", 100, 5, 20, 15)
    controller.add_enemies(new_enemy)
    assert(controller.get_enemies_list().contains(new_enemy))
    player.add_units(Knight("Lancelot", 100, 5, 10, Some(Sword("S", 50, 10, None))))
    controller.add_players(player)
    controller.Start_Game()
    assert(controller.get_who_turn.isDefined)
    assertEquals(controller.get_who_won, None)


  test("A new controller starts in the start phase: actions cannot be done"):
    setup_basic_game()
    assert(!controller.do_action(knight, Attack(), enemy))
    assert(controller.get_last_error.get.contains("phase"))
    assertEquals(controller.get_who_turn, None)

  test("Start_Game gives the first turn"):
    setup_basic_game()
    controller.Start_Game()
    assertEquals(controller.get_who_turn, Some(knight))
    assertEquals(controller.get_last_error, None)

  test("Nothing can be added after the game starts"):
    start_basic_game()
    val new_enemy = Enemy("Orc", 100, 5, 20, 15)
    controller.add_enemies(new_enemy)
    assert(!controller.get_enemies_list().contains(new_enemy))
    assert(controller.get_last_error.get.contains("phase"))
    controller.add_units_to_player(player, archer)
    assert(!controller.get_owners.contains(archer))
    controller.add_players(Players("Gary"))
    assertEquals(controller.get_players_list().size, 1)
    controller.add_panel(p1)
    assert(controller.get_panels.isEmpty)

  test("Start_Game cannot be called twice"):
    start_basic_game()
    controller.Start_Game()
    assert(controller.get_last_error.get.contains("phase"))
    assertEquals(controller.get_who_turn, Some(knight))

  test("Start_Game cannot be called after the game ended"):
    start_basic_game()
    enemy.set_health(0)
    controller.Start_Game()
    assert(controller.get_last_error.get.contains("phase"))

  test("After the game ends, an action fails with a phase error"):
    start_basic_game()
    enemy.set_health(0)
    assert(!controller.do_action(knight, Attack(), enemy))
    assert(controller.get_last_error.get.contains("phase"))

  test("Starting a game without enemies generates a random enemy"):
    player.add_units(knight)
    controller.add_players(player)
    controller.Start_Game()
    assertEquals(controller.get_enemies_list().size, 1)
    assertEquals(controller.get_who_won, None)
    assert(controller.get_who_turn.isDefined)

  test("Starting an empty game generates a random player with one character and a random enemy"):
    controller.set_random(Random(5))
    controller.Start_Game()
    assertEquals(controller.get_players_list().size, 1)
    assertEquals(controller.get_players_list().head.get_List_Units.size, 1)
    assertEquals(controller.get_enemies_list().size, 1)
    assertEquals(controller.get_who_won, None)

  test("create_default_enemy creates an enemy with the default stats and adds it to the game"):
    val e = controller.create_default_enemy()
    assertEquals(e.name, "Enemy")
    assertEquals(e.get_attack, 25)
    assert(controller.get_enemies_list().contains(e))
    assertEquals(e.getter_observer(), Some(controller))

  test("create_default_enemy does not use the enemy factory of the controller"):
    val f = Enemy_Factory()
    f.set_name("Orc")
    controller.set_enemy_factory(f)
    assertEquals(controller.create_default_enemy().name, "Enemy")

  test("create_enemy uses the enemy factory of the controller"):
    val f = Enemy_Factory()
    f.set_name("Orc")
    f.set_attack(40)
    controller.set_enemy_factory(f)
    val e = controller.create_enemy()
    assertEquals(e.name, "Orc")
    assertEquals(e.get_attack, 40)
    assert(controller.get_enemies_list().contains(e))

  test("create_default_character creates a character of the given factory and adds it to the player"):
    controller.add_players(player)
    val c = controller.create_default_character(Black_Mage_Factory(), player)
    assertEquals(c.name, "Black Mage")
    assertEquals(controller.get_owners(c), player)
    assert(player.get_List_Units.contains(c))

  test("create_character uses a Knight_Factory by default"):
    controller.add_players(player)
    val c = controller.create_character(player)
    assertEquals(c.name, "Knight")
    assertEquals(controller.get_owners(c), player)

  test("create_character uses the character factory of the controller"):
    controller.add_players(player)
    val f = White_Mage_Factory()
    f.set_name("Gandalf")
    controller.set_character_factory(f)
    val c = controller.create_character(player)
    assertEquals(c.name, "Gandalf")
    assert(player.get_List_Units.contains(c))

  test("create_player creates a player with its characters and adds it to the game"):
    val f = Player_Factory()
    f.set_name("Gary")
    f.add_character_factory(Knight_Factory())
    f.add_character_factory(Archer_Factory())
    val p = controller.create_player(f)
    assertEquals(p.name, "Gary")
    assert(controller.get_players_list().contains(p))
    assertEquals(controller.get_owners.size, 2)

  test("Units created after the game starts are not added to the game"):
    start_basic_game()
    val e = controller.create_enemy()
    assert(!controller.get_enemies_list().contains(e))
    assert(controller.get_last_error.get.contains("phase"))
    val c = controller.create_character(player)
    assert(!controller.get_owners.contains(c))

  test("generate_random_player creates a player with n characters and adds it to the game"):
    controller.set_random(Random(42))
    val p = controller.generate_random_player("Ash", 3)
    assertEquals(p.get_List_Units.size, 3)
    assert(controller.get_players_list().contains(p))
    assert(p.get_List_Units.forall(c => Random_Class(80, 120).contains(c.get_health)))
    assert(p.get_List_Units.forall(c => controller.get_owners(c) == p))

  test("generate_random_enemies creates n enemies with stats inside the ranges"):
    controller.set_random(Random(42))
    val enemies = controller.generate_random_enemies(4)
    assertEquals(enemies.size, 4)
    assert(enemies.forall(controller.get_enemies_list().contains))
    assert(enemies.forall(e => Random_Class(15, 30).contains(e.get_attack)))

  test("The same seed generates the same enemies"):
    controller.set_random(Random(7))
    val a = controller.generate_random_enemies(3).map(e => (e.get_health, e.get_attack))
    val other = GameController()
    other.set_random(Random(7))
    val b = other.generate_random_enemies(3).map(e => (e.get_health, e.get_attack))
    assertEquals(a, b)

  test("A randomly generated game can be started and played"):
    controller.set_random(Random(3))
    controller.generate_random_player("Ash", 2)
    controller.generate_random_enemies(2)
    controller.Start_Game()
    assert(controller.get_who_turn.isDefined)
    assertEquals(controller.get_who_won, None)


  test("generate_random_player gives every character an allowed weapon"):
    controller.set_random(Random(42))
    val p = controller.generate_random_player("Ash", 10)
    assert(p.get_List_Units.forall(_.get_weapon.isDefined))
    assertEquals(controller.get_last_error, None)

  test("generate_random_game creates both sides with a random number of units"):
    controller.set_random(Random(3))
    controller.generate_random_game("Ash")
    assertEquals(controller.get_players_list().size, 1)
    assertEquals(controller.get_players_list().head.name, "Ash")
    assert(Random_Class(1, 4).contains(controller.get_players_list().head.get_List_Units.size))
    assert(Random_Class(1, 5).contains(controller.get_enemies_list().size))

  test("A game created with generate_random_game can be started"):
    controller.set_random(Random(11))
    controller.generate_random_game("Ash")
    controller.Start_Game()
    assert(controller.get_who_turn.isDefined)
    assertEquals(controller.get_who_won, None)

  test("generate_random_game does nothing after the game started"):
    start_basic_game()
    controller.generate_random_game("Gary")
    assertEquals(controller.get_players_list().size, 1)
    assertEquals(controller.get_enemies_list().size, 1)
    assert(controller.get_last_error.get.contains("phase"))

  test("When the enemies win, the end message is printed"):
    start_basic_game()
    val out = java.io.ByteArrayOutputStream()
    Console.withOut(out)(knight.set_health(0))
    assert(out.toString.contains("the enemies won"))

  test("When the players win, the end message is printed"):
    start_basic_game()
    val out = java.io.ByteArrayOutputStream()
    Console.withOut(out)(enemy.set_health(0))
    assert(out.toString.contains("the players won"))
