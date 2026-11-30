package cl.uchile.dcc
package Usable_Factories
import Entities.Character

/** An abstract class Representing a template for all the factories that will create Usable_Armaments.*/
abstract class Abstract_Armament_Factory extends Armament_Factory:

  /** A variable for the name of the Armament that will be created.*/
  protected var name: String
  /** A variable for the attack_points of the Armament that will be created.*/
  protected var attack_points: Int
  /** A variable for the weight of the Armament that will be created.*/
  protected var weight: Int
  /** A variable for the owner of the Armament that will be created
   *
   * By default, it's set as None.
   * .*/
  protected var owner: Option[Character] = None

  /** A setter for the "name" variable.
   *
   * @param x A string with the new name.
   * .*/
  def set_name(x: String): scala.Unit =
    name = x

  /** A setter for the "attack_points" variable.
   * 
   * If the given value is below cero, the method does nothing.
   * @param x An Int with the new amount.
   * */
  def set_attack_points(x: Int): scala.Unit =
    if x > 0 then
      attack_points = x

  /** A setter for the "weight" variable.
   * 
   * If the given value is below cero, the method does nothing.
   * @param x An Int with the new amount.
   * */
  def set_weight(x: Int): scala.Unit =
    if x >= 0 then
      weight = x

  /** A setter for the "owner" variable.
   *
   * If it's given an Option that it's not defined, the method does nothing.
   *
   * @param x An Option with the new Character.
   * */
  def set_owner(x: Option[Character]): scala.Unit =
    if x.isDefined then
      owner = x

      
      

