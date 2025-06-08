package pokercombinations.combinations

import cards.Card
import cards.ranks.*
import cards.suits.{Club, Diamond, Heart, Spade}
import munit.FunSuite

import scala.collection.mutable.ArrayBuffer

class PairTest extends munit.FunSuite {
  var validPair: ArrayBuffer[Card] = _
  var twoPair: ArrayBuffer[Card] = _
  var threeOfAKind: ArrayBuffer[Card] = _

  override def beforeEach(context: BeforeEach): Unit = {
    validPair = ArrayBuffer(
      new Card(new Ace, new Heart),
      new Card(new Ace, new Diamond),
      new Card(new King, new Spade),
      new Card(new Queen, new Club),
      new Card(new Jack, new Heart)
    )

    twoPair = ArrayBuffer(
      new Card(new King, new Heart),
      new Card(new King, new Diamond),
      new Card(new Queen, new Spade),
      new Card(new Queen, new Club),
      new Card(new Jack, new Heart)
    )

    threeOfAKind = ArrayBuffer(
      new Card(new Jack, new Heart),
      new Card(new Jack, new Diamond),
      new Card(new Jack, new Spade),
      new Card(new Nine, new Club),
      new Card(new Eight, new Heart)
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

  test("isCombination - should reject other hands") {
    val combination = new Pair
    assert(!combination.isCombination(threeOfAKind))
  }
}