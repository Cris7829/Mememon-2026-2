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
  /** A variable for the name of the Character that will be created */
  protected var weight: Int

  protected var health_range: Random_Class = Random_Class(80, 120)

  protected var defense_range: Random_Class = Random_Class(5, 15)

  protected var weight_range: Random_Class = Random_Class(8, 20)


  def set_name(x: String): scala.Unit =
    name = x


  def set_health(x: Int): scala.Unit =
    if x > 0 then
      health = x


  def set_defense(x: Int): scala.Unit =
    if x >= 0 then
      defense = x

  
  def set_weight(x: Int): scala.Unit =
    if x > 0 then
      weight = x
  

  def randomize(r: Random): scala.Unit =
    set_health(health_range.roll(r))
    set_defense(defense_range.roll(r))
    set_weight(weight_range.roll(r))