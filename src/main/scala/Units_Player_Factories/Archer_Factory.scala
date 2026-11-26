package cl.uchile.dcc
package Units_Player_Factories
import Entities.*
import Actions.*


class Archer_Factory extends Abstract_Character_Factory:

  protected var name: String = "Archer"

  protected var health: Int = 90

  protected var defense: Int = 10

  protected var weight: Int = 12


  override def Create(): Archer =
   val x: Archer = new Archer(name, health, defense, weight)

   for y <- inventory do
     x.get_inventory += y.Create()

   if armament.isDefined then
      val w = armament.get.Create()
      x.get_inventory += w
      x.Do(Equip_Weapon(), w)

   x
  
  
  