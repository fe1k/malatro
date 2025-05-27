package pokercombinations.combinations

import jokers.Joker
import score.Score

/** Abstract base class for poker hand combinations.
 *
 * Provides default implementations for combination name handling and equality comparison.
 *
 * @constructor Creates a new poker combination with specified name and base score
 * @param _name The name of this poker combination (e.g., "Flush", "Straight")
 * @param _baseScore The base score awarded when this combination is played
 *
 */
abstract class AbstractPokerCombination(
                                         private val _name: String,
                                         private var _baseScore: Score
                                       ) extends PokerCombination {

  /** Getter for name */
  def name: String = _name
1
  /** Getter for baseScore */
  def baseScore: Score = _baseScore
  
  /** Setter for baseScore */
  def baseScore_=(newBaseScore: Score): Unit = _baseScore = newBaseScore

  def applyEffect(score: Score, j: Joker): Score = j.applyEffectToCombination(this, score)

  /** Checks if two combinations are equal (same name) */
  override def equals(obj: Any): Boolean = {
    if (obj.isInstanceOf[PokerCombination]) {
      val that = obj.asInstanceOf[PokerCombination]
      this.name == that.name
    }else{
      false
    }
  }
}
