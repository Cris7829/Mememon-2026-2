package cl.uchile.dcc
package Units_Player_Factories
import Entities.*

import scala.collection.mutable.ListBuffer

/** A Class representing the factory of the Player class.
 *
 * In the method Create, created the class, and takes the variables as parameter.
 *
 * @constructor creates a factory that have the default values in the variables.
 * */
class Player_Factory:
  /** A variable for the name of the Player that will be created.
   *
   * By default, it's set as "Player".
   */
  protected var name: String = "Player"

  /** A variable of a list of Characters_Factories, so when the player is created, it can
   * have characters in his list.
   *
   * By default, is empty.
   */
  protected val character_factories: ListBuffer[Characters_Factories] = ListBuffer()

  /** A setter for the "name" variable.
   *
   * @param x The new name.
   */
  def set_name(x: String): scala.Unit =
    name = x

  /** Add the given Characters_Factories to the list.
   *
   * @param x The new Characters_Factories.
   */
  def add_character_factory(x: Characters_Factories): scala.Unit =
    character_factories += x

  /** It the given Characters_Factories is in the character_factories list, the method
   * removes from it. Otherwise, does nothing.
   *
   * @param x The  Characters_Factories.
   */
  def remove_character_factory(x: Characters_Factories): scala.Unit =
    if character_factories.contains(x) then
      character_factories -= x

  /** It creates and returns a Players class. It uses the variable of this class as parameter for the
   * constructor of the Players.
   *
   * The method also creates each Character of each factory of the character_factories and add them into the
   * player's list.
   *
   * @return A Players.
   */
  def Create(): Players =
    val player = new Players(name)
    for f <- character_factories do
      player.add_units(f.Create())
    player
