package cl.uchile.dcc
package Usable_Factories
import Usable.*

/** A Class representing the factory of the Wand class.
 *
 * In the method Create, created the class, and takes the variables as parameter.
 * 
 * @constructor creates a factory that have the default values in the variables.
 * */
class Wand_Factory extends Abstract_Magic_Armament_Factory:
  /** A variable for the name of the Wand that will be created.
   *
   * By default, it's set as "Wand".
   * . */
  protected var name: String = "Wand"
  /** A variable for the amount of attack points of the Wand that will be created.
   *
   * By default, it's set as 10.
   * . */
  protected var attack_points: Int = 10
  /** A variable for the amount of weight of the Wand that will be created.
   *
   * By default, it's set as 4.
   * . */
  protected var weight: Int = 4
  /** A variable for the amount of magic attack points of the Wand that will be created.
   *
   * By default, it's set as 25.
   * . */
  protected var magic_attack_points: Int = 25

  /** Creates the Wand class, with the parameters that are saved in this class.
   *
   * @return The created Wand Class.
   * */
  override def Create(): Wand = new Wand(name, attack_points, weight, owner, magic_attack_points)
