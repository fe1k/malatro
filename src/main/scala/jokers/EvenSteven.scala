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
  
  /** Applies the effect of EvenSteven.
   *
   * A future implementation must analyze `playedCards` for even-ranked cards and 
   *  add mult based on their presence.
   *
   * @param playedCards The cards played in the current turn.
   * @param score The score before applying the joker effect.
   * @return A new score after applying the effect.
   */
  def applyEffect(playedCards: ArrayBuffer[Card], score: Score): Score = Score(0,0)
}
