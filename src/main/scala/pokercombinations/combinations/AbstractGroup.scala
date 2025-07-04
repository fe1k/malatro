package pokercombinations.combinations

import deck.cards.Card
import deck.cards.ranks.Rank
import jokers.Joker
import score.Score

import scala.collection.mutable
import scala.collection.mutable.ArrayBuffer


/** Abstract base class for group-based poker combinations.
 *
 * This class provides shared utility methods for identifying combinations
 * based on repeated ranks (e.g. Pair, Three of a Kind, Full House).
 *
 * Concrete subclasses must implement their own logic in `isCombination`.
 * 
 * @constructor Creates a new Group combination detector
 * @param _name The name of this combination
 * @param _baseScore The base score for this combination
 */
abstract class AbstractGroup(
                              _name: String,
                              _baseScore: Score
                            ) extends AbstractPokerCombination(_name, _baseScore) {
  /** Counts how many times each rank appears in the given cards.
   *
   * @param cards Cards to analyze.
   * @return A map from Rank to its frequency.
   */
  def countRanks(cards: ArrayBuffer[Card]): mutable.Map[Rank, Int] = {
    val rankCounts: mutable.Map[Rank, Int] = mutable.Map.empty

    for (card <- cards){
      if(rankCounts.contains(card.rank)) {
        rankCounts(card.rank) += 1
      } else {
        rankCounts(card.rank) = 1
      }
    }

    rankCounts
  }

  /** Checks if the cards contain a group (e.g., pair, triple) of the given size.
   *
   * @param cards Cards to evaluate.
   * @param n Size of the group to check for.
   * @return True if there is at least one group of size `n`, false otherwise.
   */
  def hasGroupOfSize(cards: ArrayBuffer[Card], n: Int): Boolean = {
    countRanks(cards).values.exists(_ == n)
  }

  /** Checks if there are exactly two groups of the given size (e.g., two pairs).
   *
   * @param cards Cards to evaluate.
   * @param groupSize Size of each group to check for.
   * @return True if there are exactly two groups of the given size, false otherwise.
   */
  def hasMultipleGroups(
                         cards: ArrayBuffer[Card],
                         groupSize: Int
                       ): Boolean = {
    countRanks(cards).values.count(_ == groupSize) == 2
  }

  def isCombination(cards: ArrayBuffer[Card]): Boolean
  
  def applyEffect(score: Score, j: Joker): Score

  def getRelevantCards(cards:ArrayBuffer[Card]): (ArrayBuffer[Card], ArrayBuffer[Card])
}
