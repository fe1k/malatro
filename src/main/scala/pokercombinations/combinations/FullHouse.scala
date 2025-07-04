package pokercombinations.combinations

import deck.cards.Card
import jokers.Joker
import score.Score

import scala.collection.mutable.ArrayBuffer

/** Represents the "Full House" poker combination.
 *
 * A Full House consists of three cards of one rank and two cards of another rank.
 *
 * FullHouse is a concrete implementation of `AbstractGroup` and uses its
 * helper method `countRanks` to detect if the given cards contain four
 * cards of the same rank.
 *
 * @constructor Creates a Full House combination with a base score of 40 Chips and 4 Mult.
 */
class FullHouse extends AbstractGroup(
  _name = "Full house",
  _baseScore = new Score(40, 4)
) {

  /** Determines whether the given cards contain a Full House.
   *
   * @param cards Cards to evaluate.
   * @return True if the cards contain exactly one group of three and one group of two
   *         matching ranks (in any order).
   */
  def isCombination(cards: ArrayBuffer[Card]): Boolean = {
    val counts = countRanks(cards).values.to(ArrayBuffer).sorted
    counts == ArrayBuffer(2, 3) || counts == ArrayBuffer(3, 2)
  }

  def applyEffect(score: Score, j: Joker): Score = j.applyEffectToCombination(this, score)

  def getRelevantCards(cards: ArrayBuffer[Card]): (ArrayBuffer[Card], ArrayBuffer[Card]) = {
    (cards.clone(), new ArrayBuffer[Card]())
  }
}
