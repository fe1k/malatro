package pokercombinations.combinations

import cards.Card
import cards.ranks.*
import cards.suits.{Club, Diamond, Heart, Spade}
import munit.FunSuite

import scala.collection.mutable.ArrayBuffer

class ThreeOfAKindTest extends munit.FunSuite {
  var validThreeOfAKind: ArrayBuffer[Card] = _
  var fullHouse: ArrayBuffer[Card] = _
  var twoPair: ArrayBuffer[Card] = _

  override def beforeEach(context: BeforeEach): Unit = {
    validThreeOfAKind = ArrayBuffer(
      new Card(Queen, Heart),
      new Card(Queen, Diamond),
      new Card(Queen, Spade),
      new Card(Five, Club),
      new Card(Seven, Heart)
    )

    fullHouse = ArrayBuffer(
      new Card(King, Heart),
      new Card(King, Diamond),
      new Card(King, Spade),
      new Card(Five, Club),
      new Card(Five, Heart)
    )

    twoPair = ArrayBuffer(
      new Card(Ten, Heart),
      new Card(Ten, Diamond),
      new Card(Five, Club),
      new Card(Five, Heart),
      new Card(Ace, Spade)
    )
  }

  test("isCombination - should detect three cards of same rank") {
    val combination = new ThreeOfAKind
    assert(combination.isCombination(validThreeOfAKind))
  }

  test("isCombination - should allow full house") {
    val combination = new ThreeOfAKind
    assert(combination.isCombination(fullHouse))
  }

  test("isCombination - should reject other hands") {
    val combination = new ThreeOfAKind
    assert(!combination.isCombination(twoPair))
  }
}