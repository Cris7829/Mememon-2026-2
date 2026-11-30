package cl.uchile.dcc
package Usable_Factories
import Usable.*
/** A Class representing the factory of the Strength_Player potion class.
 *
 * In the method Create, created the class, and takes the name variable as parameter.
 * @constructor creates a factory that have the default values in the variables.
 * */
class Strength_Player_Factory extends Abstract_Potion_Factory:
  /** A variable for the name of the Strength_Player potion that will be created.
   *
   * By default, it's set as "Strength".
   * . */
  protected var name: String = "Strength"

  /** Creates the Strength_Player potion class, with the parameters that are saved in this class.
   *
   * @return The created Strength_Player Class.
   */
  override def Create(): Strength_Player = new Strength_Player(name)
