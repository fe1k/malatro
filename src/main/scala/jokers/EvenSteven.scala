package jokers

import cards.Card
import cards.ranks.Rank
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

  override def applyEffectToType(kind: String, score: Score): Score = {
    if (kind == "Even") {
      Score(score.chips, score.mult + 4)
    } else{
      score
    }
  }
}
