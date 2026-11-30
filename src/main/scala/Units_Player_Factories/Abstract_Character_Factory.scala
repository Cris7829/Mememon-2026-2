package cl.uchile.dcc
package Units_Player_Factories
import Entities.*

import Usable_Factories.Usable_Factory
import scala.collection.mutable.ListBuffer
import Usable_Factories.*


/** An abstract class for any factories that creates any Character class.*/
abstract class Abstract_Character_Factory extends Abstract_Unit_Factory with Usable_Factories_Client:

   /** A variable for the inventory of the Character that will be created.
    *
    * * This variable is for any Usable_Factory no Utilizables itself.
    *
    * By default, the Character has an empty inventory.
    * */
   protected var inventory: ListBuffer[Usable_Factory] = ListBuffer()
   /** A variable for the armament that will be equipped by the Character when created.
    *
    * This variable is for Armament_Factories no Armaments itself.
    *
    * By default, it doesn't have any equipped.
    * */
   protected var armament: Option[Armament_Factory] = None
   
   /** A setter for the "armament" variable.
    *
    * @param x The new Armament factory.
    */
   def set_armament(x: Armament_Factory): scala.Unit = armament = Some(x)

   /** A setter for the "armament" variable.
    *
    * @param x The new Armament factory.
    */
   def add_to_inventory(x: Usable_Factory): scala.Unit = inventory += x

   /** It creates and returns a Character class. It uses the variable of this class as parameter for the
    * constructor of the Character.
    *
    * @return A Character.
    */
   def Create(): Character



