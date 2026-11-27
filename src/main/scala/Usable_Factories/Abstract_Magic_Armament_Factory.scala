package cl.uchile.dcc
package Usable_Factories

/** An abstract class Representing a template for all the factories that will create magic armaments.*/
abstract class Abstract_Magic_Armament_Factory extends Abstract_Armament_Factory:

  /** A variable for the magic attack points of the Magic_Armament that will be created.*/
  protected var magic_attack_points:Int

  /** A setter for the "magic_attack_points" variable.
   * 
   * If the given value is below cero, the method does nothing.
   * @param x An Int with the new amount.
   * */
  def set_magic_attack(x: Int): scala.Unit =
    if x > 0 then
      magic_attack_points = x




