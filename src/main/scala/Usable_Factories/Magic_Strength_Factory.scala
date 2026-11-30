package cl.uchile.dcc
package Usable_Factories
import Usable.*
/** A Class representing the factory of the Magic_Strength potion class.
 *
 * In the method Create, created the class, and takes the name variable as parameter.
 * 
 * @constructor creates a factory that have the default values in the variables.
 * */
class Magic_Strength_Factory extends Abstract_Potion_Factory:
  /** A variable for the name of the Magic_Strength potion that will be created.
   *
   * By default, it's set as "Magic Strength".
   * . */
  protected var name: String = "Magic Strength"

  /** Creates the Magic_Strength potion class, with the parameters that are saved in this class.
   *
   * @return The created Magic_Strength Class.
   */
  override def Create(): Magic_Strength = new Magic_Strength(name)
