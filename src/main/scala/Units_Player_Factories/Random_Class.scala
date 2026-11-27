package cl.uchile.dcc
package Units_Player_Factories
import scala.util.Random

/** A class representing a way of getting a random number between the given max and min.
 *
 * The main use is the roll method, it generates the random number.
 *
 * @param min The min value that can generate.
 * @param max The max value that can generate.
 *
 * @constructor Creates a new Random class with the given min and max values, because of the type,
 *              they can't be changed.
 * */
class Random_Class(val min: Int, val max: Int):

  /** It generates a random number between the [min,max] range.
   *
   * @param x The generator of random number of scala.
   * @return The random number.
   * */
  def roll(x: Random): Int = min + x.nextInt(max - min + 1)

  /** This method cheks if the given Int value it's in the range [min,max] or not.
   *
   * @param x the given
   * @return false if the given number is not in [min,max], otherwise true.
   * */
  def contains(x: Int): Boolean = min <= x && x <= max
