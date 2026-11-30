package cl.uchile.dcc
package Usable_Factories

/** An abstract class representing the template for any factory that creates Usable_Potions. */
abstract class Abstract_Potion_Factory extends Potion_Factory:
  
  /** A variable for the name of the Usable_Potion that will be created.*/
  protected var name: String

  /** A setter for the "name" variable.
   *
   * @param x A string with the new name.
   * */
  def set_name(x: String): scala.Unit =
    name = x
