package jokers

import cards.Card
import pokercombinations.combinations.PokerCombination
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
  extends AbstractJoker("+100 Chips if played hand contains a Straight") {

  override def applyEffectToCombination(combination: PokerCombination, score: Score): Score = 
    if (combination.name == "Straight" || combination.name == "Straight Flush") {
      Score(score.chips + 100, score.mult)
    } else{
      score
    }
  
  /** Applies the effect of DeviousJoker.
   *
   * A future implementation must analyze `playedCards` for a straight 
   * and update the score accordingly.
   *
   * @param playedCards The cards played in the current turn.
   * @param score The score before applying the joker effect.
   * @return A new score after applying the effect.
   */
  def applyEffect(playedCards: ArrayBuffer[Card], score: Score): Score = Score(0,0)
}
