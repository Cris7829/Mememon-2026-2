package cl.uchile.dcc
package Units_Player_Factories

import scala.util.Random

/** An abstract class for any factories that creates any Unit class.*/
abstract class Abstract_Unit_Factory extends Unit_Factory:
  
  /** A variable for the name of the Character that will be created */
  protected var name: String
  /** A variable for the health points of the Character that will be created */
  protected var health: Int
  /** A variable for the defense points of the Character that will be created */
  protected var defense: Int
  /** A variable for the weight of the Character that will be created */
  protected var weight: Int

  /** A variable that has a Random_Class with the optimal range value for the health points.
   * 
   * By default, [80,120] is the range.
   * 
   * The randomize method, uses so, it doesn't generate crazy random numbers.  
   * */
  protected var health_range: Random_Class = Random_Class(80, 120)
  /** A variable that has a Random_Class with the optimal range value for the defense points.
   *
   * By default, [5,15] is the range.
   *
   * The randomize method, uses so, it doesn't generate crazy random numbers.
   * */
  protected var defense_range: Random_Class = Random_Class(5, 15)
  /** A variable that has a Random_Class with the optimal range value for the defense points.
   *
   * By default, [8,20] is the range.
   *
   * The randomize method, uses so, it doesn't generate crazy random numbers.
   * */
  protected var weight_range: Random_Class = Random_Class(8, 20)

  /** A setter for the "name" variable.
   *
   * @param x The new name.
   */
  def set_name(x: String): scala.Unit =
    name = x

  /** A setter for the "health" variable.
   *
   * If the given value is below cero, the method does nothing.
   * @param x The new health amount.
   */
  def set_health(x: Int): scala.Unit =
    if x > 0 then
      health = x

  /** A setter for the "defense" variable.
   *
   * If the given value is below cero, the method does nothing.
   * @param x The new defense amount.
   */
  def set_defense(x: Int): scala.Unit =
    if x >= 0 then
      defense = x

  /** A setter for the "weight" variable.
   *
   * If the given value is below cero, the method does nothing.
   * @param x The new weight amount.
   */  
  def set_weight(x: Int): scala.Unit =
    if x > 0 then
      weight = x

  /** Set the health, defense and weight variables into a random value between the optimal range, set in 
   * each range variable.
   *
   * @param r The random scala functionality.
   */
  def randomize(r: Random): scala.Unit =
    set_health(health_range.roll(r))
    set_defense(defense_range.roll(r))
    set_weight(weight_range.roll(r))
  

    