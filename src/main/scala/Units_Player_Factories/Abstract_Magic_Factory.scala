package cl.uchile.dcc
package Units_Player_Factories
import Entities.*

import scala.util.Random

/** An abstract class for any factories that creates any Magic_Character class.*/
abstract class Abstract_Magic_Factory extends Abstract_Character_Factory:
  
  /** A variable for the mana points of the Magic_Character that will be created */
  protected var mana: Int
  /** A variable that has a Random_Class with the optimal range value for the mana points.
   *
   * By default, [80,120] is the range.
   *
   * The randomize method, uses so, it doesn't generate crazy random numbers.
   * */
  protected var mana_range: Random_Class = Random_Class(80, 120)

  /** A setter for the "mana" variable.
   *
   * If the given value is below cero, the method does nothing.
   * @param x The new mana amount.
   */
  def set_mana(x: Int): scala.Unit =
    if x >= 0 then
      mana = x

  /** Set the health, defense, weight and mana variables into a random value between the optimal range, set in 
   * each range variable.
   *
   * @param r The random scala functionality.
   */
  override def randomize(r: Random): scala.Unit =
    super.randomize(r)
    set_mana(mana_range.roll(r))

  /** It creates and returns a Magic_Character class. It uses the variable of this class as parameter for the
   * constructor of the Magic_Character.
   *
   * @return A Magic_Character.
   */
  override def Create(): Magic_Character









