package score

/** Represents a game score composed of chips and a multiplier.
 *
 * @constructor Creates a new score with specific chip amount and mult.
 *
 * @param chips The base points value (must be non-negative).
 * @param mult The multiplier factor (must be >= 1).
 *
 * @example {{{
 *            val highScore = new Score(127, 10)
 *            val total = highScore.getResult
 * }}}
 */
class Score(val chips: Int, val mult: Int) {

  /** Checks if two scores are equal (same chips and mult) */
  override def equals(obj: Any): Boolean = {
    if (obj.isInstanceOf[Score]){
      val s = obj.asInstanceOf[Score]
      chips == s.chips && mult == s.mult
    }else{
      false
    }
  }

  /** Getter for chips */
  def getChips: Int = chips

  /** Getter for mult */
  def getMult: Int = mult

  /** Getter for result of score (chips * mult) */
  def getResult: Int = chips * mult
}
