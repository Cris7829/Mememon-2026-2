package cl.uchile.dcc
package Units_Player_Factories
import Entities.*
import Actions.*
import Usable_Factories.*

/** A Class representing the factory of the Archer class.
 *
 * In the method Create, created the class, and takes the variables as parameter.
 *
 * @constructor creates a factory that have the default values in the variables.
 * */
class Archer_Factory extends Abstract_Character_Factory:

  /** The archer can equip swords, bows and wands. */
  override val allowed_armaments: List[Armament_Factory] =
    List(Sword_Factory(), Bow_Factory(), Wand_Factory())
    
  /** A variable for the name of the Archer that will be created.
   *
   * By default, it's set as "Archer".
   */
  protected var name: String = "Archer"
  /** A variable for the health points of the Archer that will be created.
   *
   * By default, it's set as 90.
   */
  protected var health: Int = 90
  /** A variable for the defense points of the Archer that will be created.
   *
   * By default, it's set as 10.
   */
  protected var defense: Int = 10
  /** A variable for the weight points of the Archer that will be created.
   *
   * By default, it's set as 12.
   */
  protected var weight: Int = 12

  /** It creates and returns an Archer class. It uses the variable of this class as parameter for the
   * constructor of the Archer.
   *
   * It also adds the inventory to the Archer and equips the armament in the "armament" variable.
   *
   * @return An Archer.
   */
  override def Create(): Archer =
   val x: Archer = new Archer(name, health, defense, weight)

   for y <- inventory do
     x.get_inventory += y.Create()

   if armament.isDefined then
      val w = armament.get.Create()
      x.get_inventory += w
      x.Do(Equip_Weapon(), w)

   x
