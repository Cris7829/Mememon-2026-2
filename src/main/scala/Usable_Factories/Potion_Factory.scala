package cl.uchile.dcc
package Usable_Factories
import Usable.*

import Entities.*

/** A trait representing any factory that creates potions.*/
trait Potion_Factory extends Usable_Factory:
 
 /** The method creates a potion so the client doesn't need to create by itself.
  *
  * @return The Usable_Potion created.
  * */
 def Create(): Usable_Potion