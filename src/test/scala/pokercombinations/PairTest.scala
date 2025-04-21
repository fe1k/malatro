package pokercombinations

import cards.Card
import cards.ranks.{Ace, King, Queen, Jack, Ten, Nine, Eight}
import cards.suits.{Heart, Diamond, Spade, Club}
import scala.collection.mutable.ArrayBuffer
import munit.FunSuite

class PairTest extends munit.FunSuite {
  var validPair: ArrayBuffer[Card] = _
  var twoPair: ArrayBuffer[Card] = _
  var threeOfAKind: ArrayBuffer[Card] = _

  override def beforeEach(context: BeforeEach): Unit = {
    validPair = ArrayBuffer(
      new Card(Ace, Heart),
      new Card(Ace, Diamond),
      new Card(King, Spade),
      new Card(Queen, Club),
      new Card(Jack, Heart)
    )

    twoPair = ArrayBuffer(
      new Card(King, Heart),
      new Card(King, Diamond),
      new Card(Queen, Spade),
      new Card(Queen, Club),
      new Card(Jack, Heart)
    )

    threeOfAKind = ArrayBuffer(
      new Card(Jack, Heart),
      new Card(Jack, Diamond),
      new Card(Jack, Spade),
      new Card(Nine, Club),
      new Card(Eight, Heart)
    )
  }

  test("isCombination - should detect exactly one pair") {
    val combination = new Pair
    assert(combination.isCombination(validPair))
  }

  test("isCombination - should reject two pair") {
    val combination = new Pair
    assert(combination.isCombination(twoPair))
  }

  test("isCombination - should reject three of a kind") {
    val combination = new Pair
    assert(!combination.isCombination(threeOfAKind))
  }
}