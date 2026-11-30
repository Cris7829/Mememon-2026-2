package cl.uchile.dcc
package Units_Player_Factories
import Entities.*
import Actions.*
import Usable_Factories.*

/** A Class representing the factory of the White_Mage class.
 *
 * In the method Create, created the class, and takes the variables as parameter.
 * 
 * @constructor creates a factory that have the default values in the variables.
 * */
class White_Mage_Factory extends Abstract_Magic_Factory:


  /** The white mage can equip bows, wands and canes. */
  override val allowed_armaments: List[Armament_Factory] =
    List(Bow_Factory(), Wand_Factory(), Cane_Factory())
    
  /** A variable for the name of the White_Mage that will be created.
   *
   * By default, it's set as "Black Mage".
   */
  protected var name: String = "White Mage"
  /** A variable for the health points of the White_Mage that will be created.
   *
   * By default, it's set as 75.
   */
  protected var health: Int = 75
  /** A variable for the defense points of the White_Mage that will be created.
   *
   * By default, it's set as 7.
   */
  protected var defense: Int = 7
  /** A variable for the weight points of the White_Mage that will be created.
   *
   * By default, it's set as 10.
   */
  protected var weight: Int = 10
  /** A variable for the mana points of the White_Mage that will be created.
   *
   * By default, it's set as 110.
   */
  protected var mana: Int = 110

  /** It creates and returns a White_Mage class. It uses the variable of this class as parameter for the
   * constructor of the White_Mage.
   *
   * It also adds the inventory to the White_Mage and equips the armament in the "armament" variable.
   *
   * @return A White_Mage.
   */
  override def Create(): White_Mage =
    val x: White_Mage = new White_Mage(name, health, defense, weight, mana)

    for y <- inventory do
      x.get_inventory += y.Create()

    if armament.isDefined then
      val w = armament.get.Create()
      x.get_inventory += w
      x.Do(Equip_Weapon(), w)

    x

