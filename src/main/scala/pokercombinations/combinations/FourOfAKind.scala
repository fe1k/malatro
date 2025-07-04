package pokercombinations.combinations

import deck.cards.Card
import deck.cards.ranks.Rank
import jokers.Joker
import score.Score

import scala.collection.mutable.ArrayBuffer

/** Represents the "Four of a Kind" poker combination.
 *
 * Four of a Kind consists of four cards of the same rank.
 *
 * FourOfAKind is a concrete implementation of `AbstractGroup` and uses its
 * helper method `hasGroupOfSize` to detect if the given cards contain four
 * cards of the same rank.
 *
 * @constructor Creates a Four of a Kind combination with a base score of 60 Chips and 7 Mult.
 */
class FourOfAKind extends AbstractGroup(
  _name = "Four of a kind",
  _baseScore = new Score(60, 7)
) {

  /** Determines whether the given cards contain four cards of the same rank.
   *
   * @param cards Cards to evaluate.
   * @return True if there is at least one group of four cards with matching ranks.
   */
  def isCombination(cards: ArrayBuffer[Card]): Boolean = {
    hasGroupOfSize(cards, 4)
  }

  def applyEffect(score: Score, j: Joker): Score = j.applyEffectToCombination(this, score)

  def getRelevantCards(cards: ArrayBuffer[Card]): (ArrayBuffer[Card], ArrayBuffer[Card]) = {
    val relevantCards = new ArrayBuffer[Card]()
    val extraCards = new ArrayBuffer[Card]()
    var fourRank: Rank = null

    for (i <- 0 until cards.size) {
      var count = 0
      for (card <- cards) {
        if (cards(i).rank == card.rank) {
          count += 1
        }
      }
      if (count >= 4) fourRank = cards(i).rank
    }

    for (card <- cards) {
      if (card.rank == fourRank && relevantCards.size < 4) {
        relevantCards += card
      } else {
        extraCards += card
      }
    }

    (relevantCards, extraCards)
  }
}