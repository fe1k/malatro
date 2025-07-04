package pokercombinations.combinations

import deck.cards.Card
import jokers.Joker
import score.Score

import scala.collection.mutable.ArrayBuffer


/** Represents the "Flush" poker combination.
 *
 * A flush is a poker hand where all five cards share the same suit,
 * regardless of their rank order.
 *
 *
 * Flush is a concrete implementation of `AbstractFlush` and uses its helper
 * method `isFlush` to detect if the given cards form a flush.
 *
 * @constructor Creates a Flush combination with a base score of 35 Chips and 4 Mult.
 */
class Flush extends AbstractFlush(
  _name = "Flush",
  _baseScore = new Score(35, 4)
) {

  /** Determines whether the given cards form a flush.
   *
   * @param cards Cards to evaluate.
   * @return True if all cards are of the same suit and there are exactly five cards.
   */
  def isCombination(cards: ArrayBuffer[Card]): Boolean = {
    isFlush(cards)
  }

  def applyEffect(score: Score, j: Joker): Score = j.applyEffectToCombination(this, score)

  def getRelevantCards(cards: ArrayBuffer[Card]): (ArrayBuffer[Card], ArrayBuffer[Card]) = {
    (cards.clone(), new ArrayBuffer[Card]())
  }
}
