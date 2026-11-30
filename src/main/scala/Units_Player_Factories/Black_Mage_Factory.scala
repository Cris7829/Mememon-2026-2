package cl.uchile.dcc
package Units_Player_Factories
import Entities.*

import Actions.Equip_Weapon
import Usable_Factories.*
/** A Class representing the factory of the Black_Mage class.
 *
 * In the method Create, created the class, and takes the variables as parameter.
 *
 * @constructor creates a factory that have the default values in the variables.
 * */
class Black_Mage_Factory extends Abstract_Magic_Factory:

  /** The black mage can equip daggers, wands and canes. */
  override val allowed_armaments: List[Armament_Factory] =
    List(Dagger_Factory(), Wand_Factory(), Cane_Factory())
    
  /** A variable for the name of the Black_Mage that will be created.
   *
   * By default, it's set as "Black Mage".
   */
  protected var name: String = "Black Mage"
  /** A variable for the health points of the Black_Mage that will be created.
   *
   * By default, it's set as 70.
   */
  protected var health: Int = 70
  /** A variable for the defense points of the Black_Mage that will be created.
   *
   * By default, it's set as 6.
   */
  protected var defense: Int = 6
  /** A variable for the weight points of the Black_Mage that will be created.
   *
   * By default, it's set as 10.
   */
  protected var weight: Int = 10
  /** A variable for the mana points of the Black_Mage that will be created.
   *
   * By default, it's set as 100.
   */
  protected var mana: Int = 100

  /** It creates and returns a Black_Mage class. It uses the variable of this class as parameter for the
   * constructor of the Black_Mage.
   *
   * It also adds the inventory to the Black_Mage and equips the armament in the "armament" variable.
   * 
   * @return A Black_Mage.
   */
  override def Create(): Black_Mage =
    val x: Black_Mage = new Black_Mage(name, health, defense, weight, mana)

    for y <- inventory do
      x.get_inventory += y.Create()

    if armament.isDefined then
      val w = armament.get.Create()
      x.get_inventory += w
      x.Do(Equip_Weapon(), w)

    x
