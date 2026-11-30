package cl.uchile.dcc
package Units_Player_Factories

import Entities.Character
import scala.util.Random

/** A trait representing any factory that creates characters. */
trait Characters_Factories extends Unit_Factory:

   /** Creates a Character with the variables of the factory.
     *
     * @return The created Character.
     */
    override def Create(): Character

    /** Creates a Character with random stats, a random allowed weapon and random potions.
     *
     * @param r The random generator to use.
     * @return The created Character.
     */
    override def Create_randomize(r: Random): Character


