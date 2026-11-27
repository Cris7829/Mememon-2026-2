package cl.uchile.dcc
package Units_Player_Factories
import Entities.*

import scala.util.Random

abstract class Abstract_Magic_Factory extends Abstract_Character_Factory:

  protected var mana: Int

  protected var mana_range: Random_Class = Random_Class(80, 120)
  
  def set_mana(x: Int): scala.Unit =
    if x >= 0 then
      mana = x

  override def randomize(r: Random): scala.Unit =
    super.randomize(r)
    set_mana(mana_range.roll(r))


  override def Create(): Magic_Character









