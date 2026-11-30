package cl.uchile.dcc
package Units_Player_Factories
import Entities.*
import Actions.*
import Usable_Factories.*


/** A Class representing the factory of the Knight class.
 *
 * In the method Create, created the class, and takes the variables as parameter.
 *
 * @constructor creates a factory that have the default values in the variables.
 * */
class Knight_Factory extends Abstract_Character_Factory:

  /** The knight can equip swords, daggers and bows. */
  override val allowed_armaments: List[Armament_Factory] =
    List(Sword_Factory(), Dagger_Factory(), Bow_Factory())
    
  /** A variable for the name of the Knight that will be created.
   *
   * By default, it's set as "Knight".
   */
  protected var name: String = "Knight"
  /** A variable for the health points of the Knight that will be created.
   *
   * By default, it's set as 120.
   */
  protected var health: Int = 120
  /** A variable for the defense points of the Knight that will be created.
   *
   * By default, it's set as 15.
   */
  protected var defense: Int = 15
  /** A variable for the weight points of the Knight that will be created.
   *
   * By default, it's set as 20.
   */
  protected var weight: Int = 20

  /** It creates and returns a Knight class. It uses the variable of this class as parameter for the
   * constructor of the Knight.
   *
   * It also adds the inventory to the Knight and equips the armament in the "armament" variable.
   *
   * @return A Knight.
   */
  override def Create(): Knight =
    val x: Knight = new Knight(name, health, defense, weight)

    for y <- inventory do
      x.get_inventory += y.Create()

    if armament.isDefined then
      val w = armament.get.Create()
      x.get_inventory += w
      x.Do(Equip_Weapon(), w)

    x

