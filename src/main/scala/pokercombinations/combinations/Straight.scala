package pokercombinations.combinations

import deck.cards.Card
import jokers.Joker
import score.Score

import scala.collection.mutable.ArrayBuffer

/** Represents the "Straight" poker combination.
 *
 * A straight is a poker hand where all five cards form a sequence of consecutive ranks,
 * regardless of their suit. The Ace can be used as both the highest card (A-K-Q-J-10)
 * or the lowest card (5-4-3-2-A).
 *
 * Straight is a concrete implementation of `AbstractStraight` and uses its helper
 * method `isStraight` to detect if the given cards form a valid straight.
 *
 * @constructor Creates a Straight combination with a base score of 30 Chips and 4 Mult.
 */
class Straight extends AbstractStraight(
  _name = "Straight",
  _baseScore = new Score(30, 4)
) {

  /** Determines whether the given cards form a straight.
   *
   * @param cards Cards to evaluate.
   * @return True if the cards form a sequence of five consecutive ranks.
   */
  def isCombination(cards: ArrayBuffer[Card]): Boolean = {
    isStraight(cards)
  }

  def applyEffect(score: Score, j: Joker): Score = j.applyEffectToCombination(this, score)

  def getRelevantCards(cards: ArrayBuffer[Card]): (ArrayBuffer[Card], ArrayBuffer[Card]) = {
    (cards.clone(), new ArrayBuffer[Card]())
  }
}
