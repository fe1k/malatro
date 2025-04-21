package pokercombinations

import cards.Card
import cards.ranks.{Ace, King, Queen, Ten, Seven, Five}
import cards.suits.{Heart, Diamond, Spade, Club}
import scala.collection.mutable.ArrayBuffer
import munit.FunSuite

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
    
    fourOfAKind = ArrayBuffer(
      new Card(Ace, Heart),
      new Card(Ace, Diamond),
      new Card(Ace, Spade),
      new Card(Ace, Club),
      new Card(King, Heart)
    )
    
    pair = ArrayBuffer(
      new Card(Seven, Heart),
      new Card(Seven, Diamond),
      new Card(Five, Club),
      new Card(Ten, Heart),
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

  test("isCombination - should reject two pair") {
    val combination = new FullHouse
    assert(!combination.isCombination(twoPair))
  }

  test("isCombination - should reject four of a kind") {
    val combination = new FullHouse
    assert(!combination.isCombination(fourOfAKind))
  }

  test("isCombination - should reject single pair") {
    val combination = new FullHouse
    assert(!combination.isCombination(pair))
  }
}