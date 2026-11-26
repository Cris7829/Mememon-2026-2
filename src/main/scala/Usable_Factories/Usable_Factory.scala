package cl.uchile.dcc
package Usable_Factories

import Usable.Utilizable


/** A trait representing any factory that creates any Utilizable.*/
trait Usable_Factory:
  
  /** The method creates a Utilizable so the client doesn't need created by itself.
   * 
   * @return The utilizable created
   * .*/
  def Create(): Utilizable

