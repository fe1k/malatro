package pokercombinations.combinations

import cards.Card
import cards.ranks.*
import cards.suits.{Club, Diamond, Heart, Spade}
import munit.FunSuite

import scala.collection.mutable.ArrayBuffer

class FourOfAKindTest extends munit.FunSuite {
  var validFourOfAKind: ArrayBuffer[Card] = _
  var invalidFourOfAKind: ArrayBuffer[Card] = _

  override def beforeEach(context: BeforeEach): Unit = {
    validFourOfAKind = ArrayBuffer(
      new Card(new Ace, new Heart),
      new Card(new Ace, new Diamond),
      new Card(new Ace, new Spade),
      new Card(new Ace, new Club),
      new Card(new King, new Heart)
    )

    invalidFourOfAKind = ArrayBuffer(
      new Card(new Queen, new Heart),
      new Card(new Queen, new Diamond),
      new Card(new Queen, new Spade),
      new Card(new Five, new Club),
      new Card(new Seven, new Heart)
    )
  }

  test("isCombination - should detect four cards of same rank") {
    val combination = new FourOfAKind
    assert(combination.isCombination(validFourOfAKind))
  }

  test("isCombination - should reject other combinations") {
    val combination = new FourOfAKind
    assert(!combination.isCombination(invalidFourOfAKind))
  }
}