package pokercombinations.combinations

import deck.cards.Card
import deck.cards.ranks.Rank
import jokers.Joker
import score.Score

import scala.collection.mutable.ArrayBuffer

/** Represents the "Pair" poker combination.
 *
 * A pair consists of two cards of the same rank.
 *
 * Pair is a concrete implementation of `AbstractGroup` and uses its helper
 * method `hasGroupOfSize` to detect if the given cards contain at least one pair.
 *
 * @constructor Creates a Pair combination with a base score of 10 Chips and 2 Mult.
 */
class Pair extends AbstractGroup(
  _name = "Pair",
  _baseScore = new Score(10, 2)
) {

  /** Determines whether the given cards contain at least one pair.
   *
   * @param cards Cards to evaluate.
   * @return True if there is at least one group of two cards with the same rank.
   */
  def isCombination(cards: ArrayBuffer[Card]): Boolean = {
    hasGroupOfSize(cards, 2)
  }

  def applyEffect(score: Score, j: Joker): Score = j.applyEffectToCombination(this, score)

  def getRelevantCards(cards: ArrayBuffer[Card]): (ArrayBuffer[Card], ArrayBuffer[Card]) = {
    val relevantCards = new ArrayBuffer[Card]()
    val extraCards = new ArrayBuffer[Card]()
    var pairRank: Rank = null
    
    for (i <- 0 until cards.size) {
      for (j <- i + 1 until cards.size) {
        if (cards(i).rank == cards(j).rank) {
          pairRank = cards(i).rank
        }
      }
    }
    
    for (card <- cards) {
      if (card.rank == pairRank) {
        relevantCards += card
      } else {
        extraCards += card
      }
    }

    (relevantCards, extraCards)
  }
}
