package pokercombinations.combinations

import cards.Card
import cards.ranks.*
import cards.suits.{Club, Diamond, Heart, Spade}
import munit.FunSuite

import scala.collection.mutable.ArrayBuffer

class FullHouseTest extends munit.FunSuite {
  var validFullHouse: ArrayBuffer[Card] = _
  var threeOfAKind: ArrayBuffer[Card] = _
  var twoPair: ArrayBuffer[Card] = _
  var fourOfAKind: ArrayBuffer[Card] = _
  var pair: ArrayBuffer[Card] = _

  override def beforeEach(context: BeforeEach): Unit = {
    validFullHouse = ArrayBuffer(
      new Card(new King, new Heart),
      new Card(new King, new Diamond),
      new Card(new King, new Spade),
      new Card(new Five, new Club),
      new Card(new Five, new Heart)
    )

    threeOfAKind = ArrayBuffer(
      new Card(new Queen, new Heart),
      new Card(new Queen, new Diamond),
      new Card(new Queen, new Spade),
      new Card(new Seven, new Club),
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

  test("isCombination - should detect a full house") {
    val combination = new FullHouse
    assert(combination.isCombination(validFullHouse))
  }

  test("isCombination - should reject three of a kind without pair") {
    val combination = new FullHouse
    assert(!combination.isCombination(threeOfAKind))
  }

  test("isCombination - should reject other hands") {
    val combination = new FullHouse
    assert(!combination.isCombination(twoPair))
  }
}