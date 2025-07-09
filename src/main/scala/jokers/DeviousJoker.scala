package jokers

import deck.cards.Card
import pokercombinations.combinations.{FourOfAKind, Straight, StraightFlush}
import score.Score

import scala.collection.mutable.ArrayBuffer

/** A specific Joker that grants bonus chips if a Straight is played.
 *
 * `DeviousJoker` is a concrete implementation of `AbstractJoker` whose ability is:
 * "+100 Chips if played hand contains a Straight". 
 * Currently, this effect is not implemented  and returns a neutral score.
 *
 * @constructor Creates a `DeviousJoker` with a predefined description.
 */
class DeviousJoker 
  extends AbstractJoker("+100 Chips if played hand contains a Straight", 
                        "Devious Joker") {

  override def applyEffectToCombination(straight: Straight, score: Score): Score = {
    score.addChips(100)
  }

  override def applyEffectToCombination(straightFlush: StraightFlush, score: Score): Score = {
    score.addChips(100)
  }
}