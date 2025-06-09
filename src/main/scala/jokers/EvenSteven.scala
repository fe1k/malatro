package jokers

import cards.Card
import cards.ranks.{Ace, Eight, Four, Rank, Six, Ten, Two}
import score.Score

import scala.collection.mutable.ArrayBuffer

/** A specific Joker that grants bonus mult based on even-ranked cards.
 *
 * `EvenSteven` is a concrete implementation of `AbstractJoker` whose ability is:
 * "Played cards with even rank give +4 Mult when scored (10, 8, 6, 4, 2)".
 * Currently, this effect is not implemented and returns a neutral score.
 *
 * @constructor Creates an `EvenSteven` joker with a predefined description.
 */
class EvenSteven 
  extends AbstractJoker("Played cards with even rank give +4 Mult when scored (10, 8, 6, 4, 2)") {

  override def applyEffectToRank(two: Two, score: Score): Score = {
    new Score(score.chips, score.mult + 4)
  }

  override def applyEffectToRank(four: Four, score: Score): Score = {
    new Score(score.chips, score.mult + 4)
  }

  override def applyEffectToRank(six: Six, score: Score): Score = {
    new Score(score.chips, score.mult + 4)
  }

  override def applyEffectToRank(eight: Eight, score: Score): Score = {
    new Score(score.chips, score.mult + 4)
  }
  
  override def applyEffectToRank(ten: Ten, score: Score): Score = {
    new Score(score.chips, score.mult + 4)
  }
}
