package cl.uchile.dcc
package Usable_Factories
import Usable.*
/** A Class representing the factory of the Dagger class.
 *
 * In the method Create, created the class, and takes the variables as parameter.
 * @constructor creates a factory that have the default values in the variables.
 * */
class Dagger_Factory extends Abstract_Armament_Factory:
  /** A variable for the name of the Armament that will be created.
   *
   * By default, it's set as "Dagger".
   * . */
  protected var name: String = "Dagger"
  /** A variable for the amount of attack points of the Dagger that will be created.
   *
   * By default, it's set as 15.
   * */
  protected var attack_points: Int = 15
  /** A variable for the amount of weight of the Dagger that will be created.
   *
   * By default, it's set as 4.
   * . */
  protected var weight: Int = 4

  /** Creates the Dagger class, with the parameters that are saved in this class.
   *
   * @return The created Dagger Class.
   *  */
  override def Create(): Dagger = new Dagger(name, attack_points, weight, owner)

