package cl.uchile.dcc
package Units_Player_Factories
import Entities.*

import Usable_Factories.Usable_Factory
import scala.collection.mutable.ListBuffer
import Usable_Factories.*



abstract class Abstract_Character_Factory extends Abstract_Unit_Factory:

   protected var inventory: ListBuffer[Usable_Factory] = ListBuffer()

   protected var armament: Option[Armament_Factory] = None

   def set_armament(x: Armament_Factory): scala.Unit = armament = Some(x)

   def add_to_inventory(x: Usable_Factory): scala.Unit = inventory += x

   def Create(): Character



