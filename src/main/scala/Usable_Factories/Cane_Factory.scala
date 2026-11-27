package cl.uchile.dcc
package Usable_Factories
import Usable.*
/** A Class representing the factory of the Cane class.
 *
 * In the method Create, created the class, and takes the variables as parameter.
 * */
class Cane_Factory extends Abstract_Magic_Armament_Factory:
  /** A variable for the name of the Armament that will be created.
   *
   * By default, it's set as "Cane".
   * 
   * @constructor creates a factory that have the default values in the variables.
   * . */
  protected var name: String = "Cane"
  /** A variable for the amount of attack points of the Cane that will be created.
   *
   * By default, it's set as 12.
   * . */
  protected var attack_points: Int = 12
  /** A variable for the amount of weight of the Cane that will be created.
   *
   * By default, it's set as 8.
   * . */
  protected var weight: Int = 8
  /** A variable for the amount of magic attack points of the Cane that will be created.
   *
   * By default, it's set as 30.
   * . */
  protected var magic_attack_points: Int = 30

  /** Creates the Cane class, with the parameters that are saved in this class.
   *
   * @return The created Cane Class.
   * */
  override def Create(): Cane = new Cane(name, attack_points, weight, owner, magic_attack_points)
  