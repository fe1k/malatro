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
      new Card(new Queen, new Heart),
      new Card(new Queen, new Diamond),
      new Card(new Queen, new Spade),
      new Card(new Five, new Club),
      new Card(new Seven, new Heart)
    )

    fullHouse = ArrayBuffer(
      new Card(new King, new Heart),
      new Card(new King, new Diamond),
      new Card(new King, new Spade),
      new Card(new Five, new Club),
      new Card(new Five, new Heart)
    )

    twoPair = ArrayBuffer(
      new Card(new Ten, new Heart),
      new Card(new Ten, new Diamond),
      new Card(new Five, new Club),
      new Card(new Five, new Heart),
      new Card(new Ace, new Spade)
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