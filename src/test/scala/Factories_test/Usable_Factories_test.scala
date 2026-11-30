package cl.uchile.dcc
package Factories_test

import munit.FunSuite
import Usable_Factories.*
import Usable.*
import Entities.*

class Usable_Factories_test extends FunSuite:
  var sword_f: Sword_Factory = Sword_Factory()
  var bow_f: Bow_Factory = Bow_Factory()
  var dagger_f: Dagger_Factory = Dagger_Factory()
  var wand_f: Wand_Factory = Wand_Factory()
  var cane_f: Cane_Factory = Cane_Factory()
  var knight: Knight = Knight("Arthur", 100, 10, 20)

  override def beforeEach(context: BeforeEach): scala.Unit =
    sword_f = Sword_Factory()
    bow_f = Bow_Factory()
    dagger_f = Dagger_Factory()
    wand_f = Wand_Factory()
    cane_f = Cane_Factory()
    knight = Knight("Arthur", 100, 10, 20)

  test("The armament factories create weapons with the default stats"):
    val s = sword_f.Create()
    assertEquals((s.name, s.get_attack_points, s.weight), ("Sword", 25, 12))
    val b = bow_f.Create()
    assertEquals((b.name, b.get_attack_points, b.weight), ("Bow", 20, 7))
    val d = dagger_f.Create()
    assertEquals((d.name, d.get_attack_points, d.weight), ("Dagger", 15, 4))

  test("The magic armament factories create weapons with the default magic attack"):
    val w = wand_f.Create()
    assertEquals((w.name, w.get_attack_points, w.weight, w.get_magic_attack_points), ("Wand", 10, 4, 25))
    val c = cane_f.Create()
    assertEquals((c.name, c.get_attack_points, c.weight, c.get_magic_attack_points), ("Cane", 12, 8, 30))

  test("Each call to Create returns a different weapon"):
    assert(sword_f.Create() ne sword_f.Create())

  test("The setters change the stats of the created weapon"):
    sword_f.set_name("Excalibur")
    sword_f.set_attack_points(60)
    sword_f.set_weight(15)
    val s = sword_f.Create()
    assertEquals(s.name, "Excalibur")
    assertEquals(s.get_attack_points, 60)
    assertEquals(s.weight, 15)

  test("The setters ignore invalid values"):
    sword_f.set_attack_points(0)
    sword_f.set_weight(-1)
    val s = sword_f.Create()
    assertEquals(s.get_attack_points, 25)
    assertEquals(s.weight, 12)

  test("set_weight accepts 0"):
    sword_f.set_weight(0)
    assertEquals(sword_f.Create().weight, 0)

  test("set_owner gives an owner to the created weapons and ignores None"):
    sword_f.set_owner(Some(knight))
    sword_f.set_owner(None)
    assertEquals(sword_f.Create().get_owner, "Arthur")

  test("set_magic_attack changes the magic attack and ignores invalid values"):
    wand_f.set_magic_attack(40)
    assertEquals(wand_f.Create().get_magic_attack_points, 40)
    wand_f.set_magic_attack(0)
    assertEquals(wand_f.Create().get_magic_attack_points, 40)


  test("The potion factories create potions with the default names"):
    assertEquals(Healing_Factory().Create().name, "Healing")
    assertEquals(Mana_Factory().Create().name, "Mana")
    assertEquals(Strength_Player_Factory().Create().name, "Strength")
    assertEquals(Magic_Strength_Factory().Create().name, "Magic Strength")

  test("set_name changes the name of the created potion"):
    val f = Healing_Factory()
    f.set_name("Big Healing")
    assertEquals(f.Create().name, "Big Healing")

  test("The created potions work as potions"):
    val f = Healing_Factory()
    knight.set_health(50)
    val potion = f.Create()
    knight.get_inventory += potion
    assert(potion.receive(Actions.Use_Potion(), knight))
    assertEquals(knight.get_health, 70)