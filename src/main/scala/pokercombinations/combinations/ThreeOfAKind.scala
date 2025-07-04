package pokercombinations.combinations

import deck.cards.Card
import deck.cards.ranks.Rank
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

  def getRelevantCards(cards: ArrayBuffer[Card]): (ArrayBuffer[Card], ArrayBuffer[Card]) = {
    val relevantCards = new ArrayBuffer[Card]()
    val extraCards = new ArrayBuffer[Card]()
    var trioRank: Rank = null

    for (i <- 0 until cards.size) {
      var count = 0
      for (card <- cards) {
        if (cards(i).rank == card.rank) {
          count += 1
        }
      }
      if (count >= 3) trioRank = cards(i).rank
    }

    for (card <- cards) {
      if (card.rank == trioRank && relevantCards.size < 3) {
        relevantCards += card
      } else {
        extraCards += card
      }
    }

    (relevantCards, extraCards)
  }
}
