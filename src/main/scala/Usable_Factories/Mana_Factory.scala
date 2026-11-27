package cl.uchile.dcc
package Usable_Factories
import Usable.*
/** A Class representing the factory of the Mana potion class.
 *
 * In the method Create, created the class, and takes the name variable as parameter.
 * 
 * 
 * @constructor creates a factory that have the default values in the variables.
 * */
class Mana_Factory extends Abstract_Potion_Factory:
  /** A variable for the name of the Mana potion that will be created.
   *
   * By default, it's set as "Mana".
   * . */
  protected var name: String = "Mana"

  /** Creates the Mana potion class, with the parameters that are saved in this class.
   *
   * @return The created Mana Class.
   */
  override def Create(): Mana = new Mana(name)