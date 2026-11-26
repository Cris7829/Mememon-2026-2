package cl.uchile.dcc
package Units_Player_Factories
import Entities.*

import Usable_Factories.Usable_Factory
import scala.collection.mutable.ListBuffer



abstract class Abstract_Character_Factory extends Abstract_Unit_Factory:

   protected var inventory: ListBuffer[Usable_Factory] = ListBuffer()

   def Create(): Character



