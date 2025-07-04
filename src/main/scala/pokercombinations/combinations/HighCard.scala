package pokercombinations.combinations

import deck.cards.Card
import jokers.Joker
import score.Score

import scala.collection.mutable.ArrayBuffer

/** Represents the "High Card" poker combination.
 *
 * A High Card hand is what a player has when no other poker combination is achieved.
 *
 * Unlike other combinations, this always returns true for `isCombination` since
 * it serves as the default case when no other combinations are present.
 *
 * @constructor Creates a High Card combination with a base score of 5 Chips and 1 Mult.
 */
class HighCard extends AbstractPokerCombination(
  _name = "High card",
  _baseScore = new Score(5, 1)
) {

  /** Always returns true as this serves as the default combination.
   *
   * @param cards Cards to evaluate (unused, as any hand has a high card)
   * @return Always true, since every hand contains at least a high card
   */
  def isCombination(cards: ArrayBuffer[Card]): Boolean = {
    true
  }

  def applyEffect(score: Score, j: Joker): Score = j.applyEffectToCombination(this, score)

  def getRelevantCards(cards:ArrayBuffer[Card]): (ArrayBuffer[Card], ArrayBuffer[Card]) = {
    if (cards.isEmpty) return (ArrayBuffer(), ArrayBuffer())

    var highestCard = cards(0)
    val relevantCards = ArrayBuffer[Card]()
    val extraCards = ArrayBuffer[Card]()

    for (i <- 1 until cards.size) {
      if (cards(i).rank.value > highestCard.rank.value) {
        extraCards += highestCard
        highestCard = cards(i)
      } else {
        extraCards += cards(i)
      }
    }
    relevantCards += highestCard
    
    (relevantCards, extraCards)
  }
}
