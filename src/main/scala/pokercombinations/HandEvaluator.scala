package pokercombinations

import cards.Card
import pokercombinations.combinations._

import scala.collection.mutable.ArrayBuffer

object HandEvaluator {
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

  def evaluate(cards: ArrayBuffer[Card]): PokerCombination = {
    combinationsInOrder.find(_.isCombination(cards)).get
  }
}
