package cl.uchile.dcc
package Usable_Factories
import Usable.*
import Entities.Character
/** A Class representing the factory of the Bow class.
 *
 * In the method Create, created the class, and takes the variables as parameter.
 * 
 * @constructor creates a factory that have the default values in the variables.
 * */
class Bow_Factory extends Abstract_Armament_Factory:

  /** A variable for the name of the Bow that will be created.
   *
   * By default, it's set as "Bow".
   * .*/
  protected var name: String = "Bow"
  /** A variable for the amount of attack points of the Bow that will be created.
   *
   * By default, it's set as 20.
   * */
  protected var attack_points: Int = 20
  /** A variable for the amount of weight of the Bow that will be created.
   *
   * By default, it's set as 7.
   * . */
  protected var weight: Int = 7

  /** Creates the Bow class, with the parameters that are saved in this class. 
   *
   * @return The created Bow Class.
   * . */
  def Create(): Bow = new Bow(name,attack_points,weight,owner)