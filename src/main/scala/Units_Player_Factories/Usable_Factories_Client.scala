package cl.uchile.dcc
package Units_Player_Factories

import Entities.Character
import Usable_Factories.*


/** A trait that represents any class that is a client of the Usable_Factories hierarchy:
 * it uses the unit factories to create armaments and potions ,
 * instead of calling their constructors directly.*/
trait Usable_Factories_Client:

  /** The armaments that the characters created by this factory can equip. */
  val allowed_armaments: List[Armament_Factory]

  /** A setter for the "armament" variable.
   *
   * @param x The new Armament factory.
   */
  def set_armament(x: Armament_Factory): scala.Unit

  /** Adds the given Usable_Factory to the inventory.
   *
   * @param x The Usable_Factory.
   */
  def add_to_inventory(x: Usable_Factory): scala.Unit

  /** It creates and returns a Character class.
   *
   * It uses the Usable_Factories to create an Armament or Potion to be added into
   * the inventory of the created Character.
   *
   * @return A Character.
   */
  def Create(): Character