package jokers

import cards.Card
import cards.suits.Suit
import pokercombinations.combinations.PokerCombination
import score.Score

import scala.collection.mutable.ArrayBuffer

/** Base trait for jokers
 *
 * Any implementation of this trait must provide the description of
 * the joker's ability.
 */
trait Joker {
  /** Gets the description of the joker's ability */
  def description: String

  /** Applies a score modifier based on the suit of the card played.
   *
   * @param suit  The suit (e.g., `Diamond`, `Heart`) to evaluate for bonus effects.
   * @param score The current score to modify.
   * @return The modified score after applying suit-based bonuses.
   *
   * @note The exact bonus (chips or multiplier) depends on the joker's effect implementation.
   */
  def applyEffectToSuit(suit: Suit, score: Score): Score

  /** Applies a score modifier based on the type of card rank (e.g., even, odd, face).
   *
   * @param kind  The type of rank to evaluate (e.g., "even", "odd", "face").
   * @param score The current score to modify.
   * @return The modified score after applying rank-type bonuses.
   *
   * @note The exact bonus (chips or multiplier) depends on the joker's effect implementation.
   */
  def applyEffectToType(kind: String, score: Score): Score

  /** Applies a score modifier based on the poker combination detected in the played hand.
   *
   * @param combination The poker combination (e.g., `Straight`, `Flush`) to evaluate.
   * @param score The current score to modify.
   * @return The modified score after applying combination-based bonuses.
   *         
   * @note The exact bonus (chips or multiplier) depends on the joker's effect implementation.
   */
  def applyEffectToCombination(combination: PokerCombination, score: Score): Score
}

