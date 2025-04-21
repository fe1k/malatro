package pokercombinations

import cards.Card
import cards.ranks.{Ace, Four, Jack, King, Seven, Three, Two}
import cards.suits.{Club, Diamond, Heart, Spade}

import scala.collection.mutable.ArrayBuffer
import munit.FunSuite

class HighCardTest extends munit.FunSuite {
  var highCardHand: ArrayBuffer[Card] = _
  var pairHand: ArrayBuffer[Card] = _

  override def beforeEach(context: BeforeEach): Unit = {
    highCardHand = ArrayBuffer(
      new Card(Ace, Heart),
      new Card(King, Diamond),
      new Card(Jack, Spade),
      new Card(Seven, Club),
      new Card(Two, Heart)
    )

    pairHand = ArrayBuffer(
      new Card(Jack, Heart),
      new Card(Jack, Diamond),
      new Card(Two, Spade),
      new Card(Three, Club),
      new Card(Four, Heart)
    )
  }

  test("isCombination - should accept any hand without combinations") {
    val combination = new HighCard
    assert(combination.isCombination(highCardHand))
  }
  
  test("isCombination - should accept any combination") {
    val combination = new HighCard
    assert(!combination.isCombination(pairHand))
  }
}
