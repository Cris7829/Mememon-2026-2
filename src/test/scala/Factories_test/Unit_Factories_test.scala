package cl.uchile.dcc
package Factories_test

import munit.FunSuite
import Units_Player_Factories.*
import Usable_Factories.*
import Entities.*
import Exceptions.*
import scala.util.Random

class Unit_Factories_test extends FunSuite:
  var knight_f: Knight_Factory = Knight_Factory()
  var archer_f: Archer_Factory = Archer_Factory()
  var thieve_f: Thieve_Factory = Thieve_Factory()
  var black_f: Black_Mage_Factory = Black_Mage_Factory()
  var white_f: White_Mage_Factory = White_Mage_Factory()
  var enemy_f: Enemy_Factory = Enemy_Factory()
  var player_f: Player_Factory = Player_Factory()

  override def beforeEach(context: BeforeEach): scala.Unit =
    knight_f = Knight_Factory()
    archer_f = Archer_Factory()
    thieve_f = Thieve_Factory()
    black_f = Black_Mage_Factory()
    white_f = White_Mage_Factory()
    enemy_f = Enemy_Factory()
    player_f = Player_Factory()
  

  test("Knight_Factory creates a Knight with the default stats"):
    val k = knight_f.Create()
    assertEquals(k.name, "Knight")
    assertEquals(k.get_health, 120)
    assertEquals(k.get_defense, 15)
    assertEquals(k.get_weight, 20)
    assertEquals(k.get_weapon, None)
    assert(k.get_inventory.isEmpty)

  test("Archer_Factory creates an Archer with the default stats"):
    val a = archer_f.Create()
    assertEquals(a.name, "Archer")
    assertEquals(a.get_health, 90)
    assertEquals(a.get_defense, 10)
    assertEquals(a.get_weight, 12)

  test("Thieve_Factory creates a Thief with the default stats"):
    val t = thieve_f.Create()
    assertEquals(t.name, "Thieve")
    assertEquals(t.get_health, 80)
    assertEquals(t.get_defense, 8)
    assertEquals(t.get_weight, 8)

  test("Black_Mage_Factory creates a Black Mage with the default stats"):
    val m = black_f.Create()
    assertEquals(m.name, "Black Mage")
    assertEquals(m.get_health, 70)
    assertEquals(m.get_defense, 6)
    assertEquals(m.get_weight, 10)
    assertEquals(m.get_mana, 100)

  test("White_Mage_Factory creates a White Mage with the default stats"):
    val m = white_f.Create()
    assertEquals(m.name, "White Mage")
    assertEquals(m.get_health, 75)
    assertEquals(m.get_defense, 7)
    assertEquals(m.get_weight, 10)
    assertEquals(m.get_mana, 110)

  test("Enemy_Factory creates an Enemy with the default stats"):
    val e = enemy_f.Create()
    assertEquals(e.name, "Enemy")
    assertEquals(e.get_health, 100)
    assertEquals(e.get_defense, 8)
    assertEquals(e.get_weight, 15)
    assertEquals(e.get_attack, 25)

  test("Each call to Create returns a different unit"):
    val k1 = knight_f.Create()
    val k2 = knight_f.Create()
    assert(k1 ne k2)
  

  test("The setters change the stats of the created unit"):
    knight_f.set_name("Arthur")
    knight_f.set_health(150)
    knight_f.set_defense(30)
    knight_f.set_weight(25)
    val k = knight_f.Create()
    assertEquals(k.name, "Arthur")
    assertEquals(k.get_health, 150)
    assertEquals(k.get_defense, 30)
    assertEquals(k.get_weight, 25)

  test("The setters ignore invalid values"):
    knight_f.set_health(0)
    knight_f.set_health(-10)
    knight_f.set_defense(-5)
    knight_f.set_weight(0)
    val k = knight_f.Create()
    assertEquals(k.get_health, 120)
    assertEquals(k.get_defense, 15)
    assertEquals(k.get_weight, 20)

  test("set_defense accepts 0"):
    knight_f.set_defense(0)
    assertEquals(knight_f.Create().get_defense, 0)

  test("set_mana changes the mana and ignores negative values"):
    black_f.set_mana(150)
    assertEquals(black_f.Create().get_mana, 150)
    black_f.set_mana(-1)
    assertEquals(black_f.Create().get_mana, 150)

  test("set_attack changes the attack of the enemy and ignores negative values"):
    enemy_f.set_attack(40)
    assertEquals(enemy_f.Create().get_attack, 40)
    enemy_f.set_attack(-1)
    assertEquals(enemy_f.Create().get_attack, 40)
  
  test("A character factory with an armament creates the character with that weapon equipped"):
    knight_f.set_name("Arthur")
    knight_f.set_armament(Sword_Factory())
    val k = knight_f.Create()
    assert(k.get_weapon.isDefined)
    assertEquals(k.get_weapon.get.get_attack_points, 25)
    assertEquals(k.get_weapon.get.get_owner, "Arthur")
    assert(k.get_inventory.isEmpty)

  test("Every character class can be created with an allowed weapon"):
    archer_f.set_armament(Bow_Factory())
    thieve_f.set_armament(Dagger_Factory())
    black_f.set_armament(Wand_Factory())
    white_f.set_armament(Cane_Factory())
    assert(archer_f.Create().get_weapon.isDefined)
    assert(thieve_f.Create().get_weapon.isDefined)
    assert(black_f.Create().get_weapon.exists(_.is_magic))
    assert(white_f.Create().get_weapon.exists(_.is_magic))
  
  test("A character factory adds its inventory to the created character"):
    knight_f.add_to_inventory(Healing_Factory())
    knight_f.add_to_inventory(Dagger_Factory())
    val k = knight_f.Create()
    assertEquals(k.get_inventory.size, 2)

  test("Two characters of the same factory do not share their items"):
    knight_f.add_to_inventory(Healing_Factory())
    val k1 = knight_f.Create()
    val k2 = knight_f.Create()
    assert(k1.get_inventory.head ne k2.get_inventory.head)

  test("A magic factory adds its inventory and armament to the created mage"):
    white_f.add_to_inventory(Mana_Factory())
    white_f.set_armament(Wand_Factory())
    val m = white_f.Create()
    assertEquals(m.get_inventory.size, 1)
    assert(m.get_weapon.isDefined)
  

  test("randomize sets the stats of a character factory inside the ranges"):
    knight_f.randomize(Random(42))
    val k = knight_f.Create()
    assert(Random_Class(80, 120).contains(k.get_health))
    assert(Random_Class(5, 15).contains(k.get_defense))
    assert(Random_Class(8, 20).contains(k.get_weight))

  test("randomize sets the mana of a magic factory inside its range"):
    black_f.randomize(Random(42))
    val m = black_f.Create()
    assert(Random_Class(80, 120).contains(m.get_mana))
    assert(Random_Class(80, 120).contains(m.get_health))

  test("randomize sets the attack of an enemy factory inside its range"):
    enemy_f.randomize(Random(42))
    val e = enemy_f.Create()
    assert(Random_Class(15, 30).contains(e.get_attack))
    assert(Random_Class(80, 120).contains(e.get_health))

  test("The same seed gives the same stats"):
    val other = Enemy_Factory()
    enemy_f.randomize(Random(7))
    other.randomize(Random(7))
    assertEquals(enemy_f.Create().get_health, other.Create().get_health)
    assertEquals(enemy_f.Create().get_attack, other.Create().get_attack)
  

  test("Random_Class.roll always returns a value inside the range"):
    val range = Random_Class(3, 6)
    val r = Random(1)
    for _ <- 1 to 100 do
      assert(range.contains(range.roll(r)))

  test("Random_Class.roll returns min when min and max are equal"):
    assertEquals(Random_Class(5, 5).roll(Random(1)), 5)

  test("Random_Class.contains includes both limits"):
    val range = Random_Class(3, 6)
    assert(range.contains(3))
    assert(range.contains(6))
    assert(!range.contains(2))
    assert(!range.contains(7))
  

  test("Player_Factory creates a player with the default name and no characters"):
    val p = player_f.Create()
    assertEquals(p.name, "Player")
    assert(p.get_List_Units.isEmpty)

  test("Player_Factory creates a player with one character per factory"):
    player_f.set_name("Ash")
    player_f.add_character_factory(knight_f)
    player_f.add_character_factory(black_f)
    val p = player_f.Create()
    assertEquals(p.name, "Ash")
    assertEquals(p.get_List_Units.size, 2)

  test("remove_character_factory removes the factory and does nothing if it is not there"):
    player_f.add_character_factory(knight_f)
    player_f.add_character_factory(archer_f)
    player_f.remove_character_factory(knight_f)
    player_f.remove_character_factory(thieve_f)
    assertEquals(player_f.Create().get_List_Units.size, 1)

  test("Every allowed armament can be equipped by its character"):
    for f <- List(knight_f, archer_f, thieve_f, black_f, white_f) do
      for w <- f.allowed_armaments do
        f.set_armament(w)
        assert(f.Create().get_weapon.isDefined)

  test("Create_randomize creates a character with stats inside the ranges, a weapon and at most 2 potions"):
    val k = knight_f.Create_randomize(Random(42))
    assert(Random_Class(80, 120).contains(k.get_health))
    assert(Random_Class(5, 15).contains(k.get_defense))
    assert(Random_Class(8, 20).contains(k.get_weight))
    assert(k.get_weapon.isDefined)
    assert(k.get_inventory.size <= 2)

  test("Create_randomize works for every character class"):
    val r = Random(1)
    for f <- List(knight_f, archer_f, thieve_f, black_f, white_f) do
      for _ <- 1 to 5 do
        assert(f.Create_randomize(r).get_weapon.isDefined)

  test("Create_randomize does not accumulate potions between calls"):
    val r = Random(2)
    for _ <- 1 to 20 do
      assert(knight_f.Create_randomize(r).get_inventory.size <= 2)

  test("Create_randomize replaces the inventory set before"):
    knight_f.add_to_inventory(Healing_Factory())
    knight_f.add_to_inventory(Healing_Factory())
    knight_f.add_to_inventory(Healing_Factory())
    assert(knight_f.Create_randomize(Random(4)).get_inventory.size <= 2)

  test("Create_randomize creates an enemy with stats inside the ranges"):
    val e = enemy_f.Create_randomize(Random(42))
    assert(Random_Class(15, 30).contains(e.get_attack))
    assert(Random_Class(80, 120).contains(e.get_health))
    assert(Random_Class(5, 15).contains(e.get_defense))

  test("The same seed creates the same random character"):
    val a = knight_f.Create_randomize(Random(7))
    val b = Knight_Factory().Create_randomize(Random(7))
    assertEquals(a.get_health, b.get_health)
    assertEquals(a.get_defense, b.get_defense)
    assertEquals(a.get_inventory.size, b.get_inventory.size)
    assertEquals(a.get_weapon.get.name, b.get_weapon.get.name)