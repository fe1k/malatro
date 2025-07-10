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
class Score(private val _chips: Int, private val _mult: Int) {

  /** Getter for chips */
  def chips: Int = _chips

  /** Getter for mult */
  def mult: Int = _mult

  /** Getter for result (chips * mult) */
  def result: Int = _chips * _mult

  /** 
   * Returns a new Score with added chips.
   * 
   * @param newChips Amount of chips to add
   * @return New Score with updated chips
   */
  def addChips(newChips: Int): Score = new Score(chips + newChips, mult)

  /**
   * Returns a new Score with added mult.
   *
   * @param newMult Amount of mult to add
   * @return New Score with updated mult
   */
  def addMult(newMult: Int): Score = new Score(chips, mult + newMult)
  
  /** Checks if two scores are equal (same chips and mult) */
  override def equals(obj: Any): Boolean = {
    if (obj.isInstanceOf[Score]){
      val that = obj.asInstanceOf[Score]
      this.chips == that.chips && this.mult == that.mult
    }else{
      false
    }
  }

  override def toString: String = {
    s"$_chips chips x $_mult mult = ${this.result}"
  }
}
