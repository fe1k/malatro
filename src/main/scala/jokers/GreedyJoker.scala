package jokers

import cards.Card
import cards.suits.Suit
import score.Score

import scala.collection.mutable.ArrayBuffer

/** A specific Joker that grants bonus mult based on diamond-suited cards.
 *
 * `GreedyJoker` is a concrete implementation of `AbstractJoker` whose ability is:
 * "Played cards with Diamond suit give +3 Mult when scored".
 * Currently, this effect is not implemented and the method returns a neutral score.
 *
 * @constructor Creates a `GreedyJoker` joker with a predefined description.
 */
class GreedyJoker 
  extends AbstractJoker("Played cards with Diamond suit give +3 Mult when scored") {

  override def applyEffectToSuit(suit: Suit, score: Score): Score = {
    if (suit.name == "Diamond") {
      Score(score.chips, score.mult + 4)
    } else{
      score
    }
  }
}
