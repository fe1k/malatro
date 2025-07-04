package pokercombinations.combinations

import deck.cards.Card
import deck.cards.ranks.Rank
import jokers.Joker
import score.Score

import scala.collection.mutable.ArrayBuffer

/** Represents the "Two Pair" poker combination.
 *
 * Two Pair consists of two different pairs of cards (two cards of one rank and two cards
 * of another rank)
 *
 * TwoPair is a concrete implementation of `AbstractGroup` and uses its helper
 * method `hasMultipleGroups` to detect if the given cards contain at least two pairs.
 *
 * @constructor Creates a Two Pair combination with a base score of 20 Chips and 2 Mult.
 */
class TwoPair extends AbstractGroup(
  _name = "Two pair",
  _baseScore = new Score(20, 2)
) {

  /** Determines whether the given cards contain at least two distinct pairs.
   *
   * @param cards Cards to evaluate.
   * @return True if there are at least two groups of two cards with matching ranks.
   */
  def isCombination(cards: ArrayBuffer[Card]): Boolean = {
    hasMultipleGroups(cards, 2)
  }

  def applyEffect(score: Score, j: Joker): Score = j.applyEffectToCombination(this, score)

  def getRelevantCards(cards: ArrayBuffer[Card]): (ArrayBuffer[Card], ArrayBuffer[Card]) = {
    val relevantCards = new ArrayBuffer[Card]()
    val extraCards = new ArrayBuffer[Card]()
    val pairRanks = new ArrayBuffer[Rank]()
    
    for (i <- 0 until cards.size) {
      for (j <- i + 1 until cards.size) {
        if (cards(i).rank == cards(j).rank && !pairRanks.contains(cards(i).rank)) {
          pairRanks += cards(i).rank
        }
      }
    }
    
    for (rank <- pairRanks) {
      var count = 0
      for (card <- cards) {
        if (card.rank == rank && count < 2) {
          relevantCards += card
          count += 1
        }
      }
    }
    
    for (card <- cards) {
      if (!relevantCards.contains(card)) {
        extraCards += card
      }
    }

    (relevantCards, extraCards)
  }
}
