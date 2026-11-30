package cl.uchile.dcc
package Units_Player_Factories
import Entities.*
import scala.util.Random

/** A trait representing any factory that creates units.*/
trait Unit_Factory:
  
  /** The method creates a Unit so the client doesn't need to create by itself.
   * 
   * Each class has his variables that will be the parameters to create the class.
   *
   * @return The Unit created
   */
  def Create(): Unity


  /** Creates a unit with random stats within the ranges of the factory.
   *
   * @param r The random generator to use.
   * @return The created unit.
   */
  def Create_randomize(r: Random): Unity
  