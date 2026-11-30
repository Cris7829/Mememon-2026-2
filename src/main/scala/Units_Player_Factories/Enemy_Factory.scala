package cl.uchile.dcc
package Units_Player_Factories
import Entities.*

import scala.util.Random

/** A Class representing the factory of the Enemy class.
 *
 * In the method Create, created the class, and takes the variables as parameter.
 * */
class Enemy_Factory extends Abstract_Unit_Factory:

  /** A variable for the name of the Enemy that will be created.
   * 
   * By default, is set as "Enemy".
   * */
  protected var name: String = "Enemy"
  /** A variable for the health points of the Enemy that will be created.
   * 
   * By default, is set as 100.
   * */
  protected var health: Int = 100
  /** A variable for the defense points of the Enemy that will be created. 
   * 
   * By default, is set as 8.
   * */
  protected var defense: Int = 8
  /** A variable for the weight of the Enemy that will be created. 
   * By default, is set as 15.
   * */
  protected var weight: Int = 15
  /** A variable for the attack points of the Enemy that will be created.
   * 
   * By default, is set as 25.
   * */
  protected var attack: Int = 25

  /** A variable that has a Random_Class with the optimal range value for the attack points.
   *
   * By default, [15,30] is the range.
   *
   * The randomize method, uses so, it doesn't generate crazy random numbers.
   * */
  protected var attack_range: Random_Class = Random_Class(15, 30)

  /** A setter for the "attack" variable.
   *
   * If the given value is below cero, the method does nothing.
   * 
   * @param x The new attack points amount.
   */
  def set_attack(x: Int): scala.Unit =
    if x >= 0 then
      attack = x

  /** It creates and returns an Enemy class. It uses the variable of this class as parameter for the
   * constructor of the Enemy.
   *
   * @return An Enemy.
   */
  override def Create(): Enemy = new Enemy(name, health, defense, weight, attack)

  /** Set the health, defense, weight and attack variables into a random value between the optimal range, set in 
   * each range variable.
   *
   * @param r The random scala functionality.
   */
  override def randomize(r: Random): scala.Unit =
    super.randomize(r)
    set_attack(attack_range.roll(r))


  /** Creates an enemy with random health, defense, weight and attack within the ranges of the factory.
   *
   * @param r The random generator.
   * @return The Enemy created.
   */
  override def Create_randomize(r: Random): Enemy =
    randomize(r)
    Create()  