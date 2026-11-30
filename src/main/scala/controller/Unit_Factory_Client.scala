package cl.uchile.dcc
package controller

import Entities.*
import Units_Player_Factories.*


/** A trait that represents any class that is a client of the Unit_Factory hierarchy:
 * it uses the unit factories to create enemies, characters and players,
 * instead of calling their constructors directly.*/
trait Unit_Factory_Client:

  /** Creates an Enemy using the default variables.
   *
   * @return The Enemy created.
   * */
  def create_default_enemy(): Enemy

  /** Creates an Enemy class.
   *
   * @return The created enemy.
   */
  def create_enemy(): Enemy

  /** Creates a character with the default stats of the given factory.
   *
   * @param f The factory of the class of the Character, with its default stats.
   * @param player The Player.
   * @return The created Character.
   */
  def create_default_character(f: Abstract_Character_Factory, player: Players): Character

  /** Creates a Character with the current character factory.
   *
   * @param player The Player
   * @return The created Character.
   */
  def create_character(player: Players): Character

  /** Creates the given Player_Factory.
   *
   * @param f The Player_Factory.
   * @return The Players class created.
   * */
  def create_player(f: Player_Factory): Players


  /** Creates a player with the given number of characters.
   *
   * @param name The name of the player.
   * @param n The number of characters of the player.
   * @return The created player.
   */
  def generate_random_player(name: String, n: Int): Players

  /** Creates the given number of enemies with random stats.
   *
   * @param n The number of enemies.
   * @return The list of created enemies.
   */
  def generate_random_enemies(n: Int): List[Enemy]

  /** Initializes a random game, creating both sides with their resources.
   *
   * @param player_name The name of the player.
   */
  def generate_random_game(player_name: String): scala.Unit
