package cl.uchile.dcc
package Units_Player_Factories
import Entities.*
import Actions.*

import Usable_Factories.*

/** A Class representing the factory of the Thieve class.
 *
 * In the method Create, created the class, and takes the variables as parameter.
 *
 * @constructor creates a factory that have the default values in the variables.
 * */
class Thieve_Factory extends Abstract_Character_Factory:

  /** The thief can equip swords and daggers. */
  override val allowed_armaments: List[Armament_Factory] =
    List(Sword_Factory(), Dagger_Factory())
    
  /** A variable for the name of the Thieve that will be created.
   *
   * By default, it's set as "Thieve".
   */
  protected var name: String = "Thieve"
  /** A variable for the health points of the Thieve that will be created.
   *
   * By default, it's set as 80.
   */
  protected var health: Int = 80
  /** A variable for the defense points of the Thieve that will be created.
   *
   * By default, it's set as 8.
   */
  protected var defense: Int = 8
  /** A variable for the weight points of the Thieve that will be created.
   *
   * By default, it's set as 8.
   */
  protected var weight: Int = 8


  /** It creates and returns a Thieve class. It uses the variable of this class as parameter for the
   * constructor of the Thieve.
   *
   * It also adds the inventory to the Thieve and equips the armament in the "armament" variable.
   *
   * @return A Thieve.
   */
  override def Create(): Thieve =
    val x: Thieve = new Thieve(name, health, defense, weight)

    for y <- inventory do
      x.get_inventory += y.Create()

    if armament.isDefined then
      val w = armament.get.Create()
      x.get_inventory += w
      x.Do(Equip_Weapon(), w)

    x


