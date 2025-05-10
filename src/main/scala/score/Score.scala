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
class Score(private var _chips: Int, private var _mult: Int) {

  /** Getter for chips */
  def chips: Int = _chips

  /** Getter for mult */
  def mult: Int = _mult

  /** Getter for result (chips * mult) */
  def result: Int = _chips * _mult

  /** Setter for chips */
  def chips_=(newChips: Int): Unit = _chips = newChips

  /** Setter for mult */
  def mult_=(newMult: Int): Unit = _mult = newMult

  /** Checks if two scores are equal (same chips and mult) */
  override def equals(obj: Any): Boolean = {
    if (obj.isInstanceOf[Score]){
      val that = obj.asInstanceOf[Score]
      this.chips == that.chips && this.mult == that.mult
    }else{
      false
    }
  }
}
