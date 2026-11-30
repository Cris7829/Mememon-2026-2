package cl.uchile.dcc
package Usable_Factories
import Usable.*

/** A Class representing the factory of the Sword class.
 *
 * In the method Create, created the class, and takes the variables as parameter.
 * 
 * 
 * @constructor creates a factory that have the default values in the variables.
 * */
class Sword_Factory extends Abstract_Armament_Factory:
  /** A variable for the name of the Sword that will be created.
   *
   * By default, it's set as "Sword".
   * */
  protected var name: String = "Sword"
  /** A variable for the amount of attack points of the Sword that will be created.
   *
   * By default, it's set as 25.
   * */
  protected var attack_points: Int = 25
  /** A variable for the amount of weight of the Sword that will be created.
   *
   * By default, it's set as 12.
   * . */
  protected var weight: Int = 12
  
  /** Creates the Sword class, with the parameters that are saved in this class.
   *
   * @return The created Sword Class.
   *         . */
  override def Create(): Sword = new Sword(name, attack_points, weight, owner)
