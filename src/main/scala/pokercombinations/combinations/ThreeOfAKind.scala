package pokercombinations.combinations

import cards.Card
import jokers.Joker
import score.Score

import scala.collection.mutable.ArrayBuffer

/** Represents the "Three of a Kind" poker combination.
 *
 * Three of a Kind consists of three cards of the same rank.
 *
 * ThreeOfAKind is a concrete implementation of `AbstractGroup` and uses its
 * helper method `hasGroupOfSize` to detect if the given cards contain three
 * cards of the same rank.
 *
 * @constructor Creates a Three of a Kind combination with a base score of 30 Chips and 3 Mult.
 */
class ThreeOfAKind extends AbstractGroup(
  _name = "Three of a kind",
  _baseScore = new Score(30, 3)
) {

  /** Determines whether the given cards contain three cards of the same rank.
   *
   * @param cards Cards to evaluate.
   * @return True if there is at least one group of three cards with matching ranks.
   */
  def isCombination(cards: ArrayBuffer[Card]): Boolean = {
    hasGroupOfSize(cards, 3)
  }

  def applyEffect(score: Score, j: Joker): Score = j.applyEffectToCombination(this, score)
}
