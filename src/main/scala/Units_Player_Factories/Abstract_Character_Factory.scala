package cl.uchile.dcc
package Units_Player_Factories
import Entities.*

import Usable_Factories.Usable_Factory
import scala.collection.mutable.ListBuffer
import Usable_Factories.*
import scala.util.Random
import scala.collection.mutable.ListBuffer


/** An abstract class for any factories that creates any Character class.*/
abstract class Abstract_Character_Factory extends Abstract_Unit_Factory with Usable_Factories_Client with Characters_Factories:

   /** The armaments that the characters created by this factory can equip. */
   val allowed_armaments: List[Armament_Factory]

   /** The factories of the potions that a random character can receive. */
   private val random_potions: List[() => Potion_Factory] =
      List(() => Healing_Factory(), () => Strength_Player_Factory(),
         () => Mana_Factory(), () => Magic_Strength_Factory())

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

   /** Adds the given Usable_Factory to the inventory.
    *
    * @param x The Usable_Factory.
    */
   def add_to_inventory(x: Usable_Factory): scala.Unit = inventory += x

   /** It creates and returns a Character class. It uses the variable of this class as parameter for the
    * constructor of the Character.
    *
    * @return A Character.
    */
   def Create(): Character


   /** Creates a character with random stats within the ranges of the factory, a random weapon
    * allowed for its class and between 0 and 2 random potions in its inventory.
    *
    * @param r The random generator to use.
    * @return The created character.
    */
   def Create_randomize(r: Random): Character =
      randomize(r)
      set_armament(allowed_armaments(r.nextInt(allowed_armaments.size)))
      inventory = ListBuffer()
      for _ <- 1 to r.nextInt(3) do
         add_to_inventory(random_potions(r.nextInt(random_potions.size))())
      Create()





