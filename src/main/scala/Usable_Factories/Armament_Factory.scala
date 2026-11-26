package cl.uchile.dcc
package Usable_Factories
import Usable.*
import Entities.*

/** A trait representing any factory that creates Armaments.*/
trait Armament_Factory extends Usable_Factory:

 /** The method creates an armament so the client doesn't need to create by itself.
  *
  * @return The Usable_Armament created
  * .*/
 def Create(): Usable_Armament
