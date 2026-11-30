package cl.uchile.dcc
package Usable_Factories
import Usable.*

/** A Class representing the factory of the Healing potion class.
 * 
 * In the method Create, created the class, and takes the name variable as parameter.
 * 
 * @constructor creates a factory that have the default values in the variables.
 * */
class Healing_Factory extends Abstract_Potion_Factory:
  /** A variable for the name of the Healing potion that will be created.
   *
   * By default, it's set as "Healing".
   * . */
  protected var name: String = "Healing"

  /** Creates the Healing potion class, with the parameters that are saved in this class.
   *
   * @return The created Healing Class.
   */
  override def Create(): Healing = new Healing(name)
