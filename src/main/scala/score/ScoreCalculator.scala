package score

import deck.cards.Card
import jokers.Joker
import pokercombinations.HandEvaluator

import scala.collection.mutable.ArrayBuffer

/** Object for calculating poker hand scores based on played cards and active jokers.
 *
 * Provides functionality to compute the total score by:
 * 1. Evaluating the poker combination formed by the cards
 * 2. Applying base score from the combination
 * 3. Adding individual card values
 * 4. Applying all joker effects
 */
object ScoreCalculator {

  /** Calculates the complete score for a set of played cards and active jokers.
   *
   * The calculation follows these steps:
   * 1. Identifies the highest-value poker combination (e.g., Straight Flush, Full House)
   * 2. Applies the base chips and multiplier from the combination
   * 3. Calculates the score of each card (adds chips and applies jokers' effect when necessary)
   * 4. Applies combination effects from jokers when necessary
   *
   * @param cards  The cards played in the current hand (1 to 5 cards)
   * @param jokers The active jokers modifying the score (0 to 2 jokers)
   * @return The final computed Score
   */
  def calculateScore(cards: ArrayBuffer[Card], jokers: ArrayBuffer[Joker]): Score = {
    val combination = HandEvaluator.evaluate(cards)
    var score = combination.baseScore

    val (relevantCards, extraCards) = combination.getRelevantCards(cards)

    relevantCards.foreach(card => score = card.applyScore(score, jokers))
    jokers.foreach(joker => score = combination.applyEffect(score, joker))

    score
  }
}
