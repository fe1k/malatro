package pokercombinations

import deck.cards.Card
import pokercombinations.combinations._

import scala.collection.mutable.ArrayBuffer

/** Object that evaluates given cards according to standard poker combinations.
 *
 * Contains the complete poker hand hierarchy and evaluates a given set of cards
 * against all possible combinations in order of descending value (from strongest
 * to weakest combination). Returns the highest-ranking valid combination found.
 *
 * The evaluation order follows standard poker rules:
 * 1. Straight Flush
 * 2. Four of a Kind
 * 3. Full House
 * 4. Flush
 * 5. Straight
 * 6. Three of a Kind
 * 7. Two Pair
 * 8. Pair
 * 9. High Card (always matches if no other combination is found)
 */
object HandEvaluator {

  /** Ordered list of all poker combinations from strongest to weakest. */
  private val combinationsInOrder: List[PokerCombination] = List(
    new StraightFlush,
    new FourOfAKind,
    new FullHouse,
    new Flush,
    new Straight,
    new ThreeOfAKind,
    new TwoPair,
    new Pair,
    new HighCard
  )

  /** Evaluates cards and returns the highest-ranking valid poker combination.
   *
   * @param cards The cards to evaluate
   * @return The strongest valid PokerCombination for the given cards
   * @note Will always return at least HighCard as it's the default combination
   * @example
   * {{{
   * val hand = ArrayBuffer(card1, card2, card3, card4, card5)
   * val bestCombo = HandEvaluator.evaluate(hand)
   * }}}
   */
  def evaluate(cards: ArrayBuffer[Card]): PokerCombination = {
    combinationsInOrder.find(_.isCombination(cards)).get
  }
}
