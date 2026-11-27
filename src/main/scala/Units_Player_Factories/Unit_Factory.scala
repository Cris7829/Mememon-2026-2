package cl.uchile.dcc
package Units_Player_Factories
import Entities.*

/** A trait representing any factory that creates units.*/
trait Unit_Factory:
  
  /** The method creates a Unit so the client doesn't need to create by itself.
   * 
   * Each class has his variables that will be the parameters to create the class.
   *
   * @return The Unit created
   */
  def Create(): Unity
  