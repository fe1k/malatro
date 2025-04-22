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
      new Card(King, Heart),
      new Card(King, Diamond),
      new Card(King, Spade),
      new Card(Five, Club),
      new Card(Five, Heart)
    )
    
    threeOfAKind = ArrayBuffer(
      new Card(Queen, Heart),
      new Card(Queen, Diamond),
      new Card(Queen, Spade),
      new Card(Seven, Club),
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