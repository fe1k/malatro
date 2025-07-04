package pokercombinations.combinations

import deck.cards.Card
import jokers.Joker
import score.Score

import scala.collection.mutable.ArrayBuffer

/** Represents the "Straight Flush" poker combination.
 *
 * A Straight Flush is a hand that contains five cards of sequential rank,
 * all the same suit.
 *
 * This combination combines the requirements of both a Straight and a Flush,
 * using instances of these classes to verify each condition separately.
 *
 * @constructor Creates a Straight Flush combination with a base score of 100 Chips and 8 Mult.
 */
class StraightFlush extends AbstractPokerCombination(
  _name = "Straight flush",
  _baseScore = new Score(100, 8)
) {

  /** Internal Straight validator used for combination checking */
  private val straight = new Straight

  /** Internal Flush validator used for combination checking */
  private val flush = new Flush

  /** Determines whether the given cards form a valid Straight Flush.
   *
   * @param cards Cards to evaluate (must contain exactly five cards)
   * @return True if the cards are both sequential in rank and of the same suit
   */
  def isCombination(cards: ArrayBuffer[Card]): Boolean = {
    straight.isStraight(cards) && flush.isFlush(cards)
  }
  
  def applyEffect(score: Score, j: Joker): Score = j.applyEffectToCombination(this, score)

  def getRelevantCards(cards: ArrayBuffer[Card]): (ArrayBuffer[Card], ArrayBuffer[Card]) = {
    (cards.clone(), new ArrayBuffer[Card]())
  }
}
