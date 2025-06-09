package jokers

import cards.Card
import cards.ranks.{Ace, Jack, King, Queen}
import score.Score

import scala.collection.mutable.ArrayBuffer

/** A specific Joker that grants bonus chips based on face cards.
 *
 * `ScaryFace` is a concrete implementation of `AbstractJoker` whose ability is:
 * "Played face cards give +30 Chips when scored".
 * Currently, this effect is not implemented and the method returns a neutral score.
 *
 * @constructor Creates a `ScaryFace` joker with a predefined description.
 */
class ScaryFace
  extends AbstractJoker("Played face cards give +30 Chips when scored") {

  override def applyEffectToRank(jack: Jack, score: Score): Score = {
    new Score(score.chips + 30, score.mult)
  }

  override def applyEffectToRank(queen: Queen, score: Score): Score = {
    new Score(score.chips + 30, score.mult)
  }

  override def applyEffectToRank(king: King, score: Score): Score = {
    new Score(score.chips + 30, score.mult)
  }
}