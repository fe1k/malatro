package jokers

import deck.cards.Card
import deck.cards.suits.{Diamond, Suit}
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
  extends AbstractJoker("Played cards with Diamond suit give +3 Mult when scored", 
                        "GreedyJoker") {

  override def applyEffectToSuit(diamond: Diamond, score: Score): Score = {
    score.addMult(3)
  }
}
