package jokers

import deck.cards.Card
import deck.cards.ranks.{Ace, Eight, Five, Four, Jack, King, Nine, Queen, Seven, Six, Ten, Three, Two}
import deck.cards.suits.{Club, Diamond, Heart, Spade, Suit}
import pokercombinations.combinations.{Flush, FourOfAKind, FullHouse, HighCard, Pair, PokerCombination, Straight, StraightFlush, ThreeOfAKind, TwoPair}
import score.Score

import scala.collection.mutable.ArrayBuffer

/** Base trait for jokers.
 *
 * Any implementation of this trait must provide the description of
 * the joker's ability.
 *
 * Jokers can modify the score based on:
 * - the suit of the cards played,
 * - the rank of the cards played,
 * - the poker combination achieved.
 *
 * Each Joker decides which interactions it affects.
 * The default behavior is to apply no bonus (return the original score).
 */
trait Joker {

  /** Gets the description of the joker's ability. */
  def description: String

  /** Getter for name */
  def name: String

  /** Applies a score modifier based on a Club suit card. */
  def applyEffectToSuit(club: Club, score: Score): Score

  /** Applies a score modifier based on a Diamond suit card. */
  def applyEffectToSuit(diamond: Diamond, score: Score): Score

  /** Applies a score modifier based on a Heart suit card. */
  def applyEffectToSuit(heart: Heart, score: Score): Score

  /** Applies a score modifier based on a Spade suit card. */
  def applyEffectToSuit(spade: Spade, score: Score): Score

  /** Applies a score modifier based on an Ace rank. */
  def applyEffectToRank(ace: Ace, score: Score): Score

  /** Applies a score modifier based on a Two rank. */
  def applyEffectToRank(two: Two, score: Score): Score

  /** Applies a score modifier based on a Three rank. */
  def applyEffectToRank(three: Three, score: Score): Score

  /** Applies a score modifier based on a Four rank. */
  def applyEffectToRank(four: Four, score: Score): Score

  /** Applies a score modifier based on a Five rank. */
  def applyEffectToRank(five: Five, score: Score): Score

  /** Applies a score modifier based on a Six rank. */
  def applyEffectToRank(six: Six, score: Score): Score

  /** Applies a score modifier based on a Seven rank. */
  def applyEffectToRank(seven: Seven, score: Score): Score

  /** Applies a score modifier based on an Eight rank. */
  def applyEffectToRank(eight: Eight, score: Score): Score

  /** Applies a score modifier based on a Nine rank. */
  def applyEffectToRank(nine: Nine, score: Score): Score

  /** Applies a score modifier based on a Ten rank. */
  def applyEffectToRank(ten: Ten, score: Score): Score

  /** Applies a score modifier based on a Jack rank. */
  def applyEffectToRank(jack: Jack, score: Score): Score

  /** Applies a score modifier based on a Queen rank. */
  def applyEffectToRank(queen: Queen, score: Score): Score

  /** Applies a score modifier based on a King rank. */
  def applyEffectToRank(king: King, score: Score): Score

  /** Applies a score modifier based on High Card poker combination. */
  def applyEffectToCombination(highCard: HighCard, score: Score): Score

  /** Applies a score modifier based on Pair poker combination. */
  def applyEffectToCombination(pair: Pair, score: Score): Score

  /** Applies a score modifier based on Two Pair poker combination. */
  def applyEffectToCombination(twoPair: TwoPair, score: Score): Score

  /** Applies a score modifier based on Three of a Kind poker combination. */
  def applyEffectToCombination(threeOfAKind: ThreeOfAKind, score: Score): Score

  /** Applies a score modifier based on Straight poker combination. */
  def applyEffectToCombination(straight: Straight, score: Score): Score

  /** Applies a score modifier based on Flush poker combination. */
  def applyEffectToCombination(flush: Flush, score: Score): Score

  /** Applies a score modifier based on Full House poker combination. */
  def applyEffectToCombination(fullHouse: FullHouse, score: Score): Score

  /** Applies a score modifier based on Four of a Kind poker combination. */
  def applyEffectToCombination(fourOfAKind: FourOfAKind, score: Score): Score

  /** Applies a score modifier based on Straight Flush poker combination. */
  def applyEffectToCombination(straightFlush: StraightFlush, score: Score): Score
}


