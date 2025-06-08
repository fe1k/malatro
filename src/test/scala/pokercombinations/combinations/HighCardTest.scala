package pokercombinations.combinations

import cards.Card
import cards.ranks.*
import cards.suits.{Club, Diamond, Heart, Spade}
import munit.FunSuite

import scala.collection.mutable.ArrayBuffer

class HighCardTest extends munit.FunSuite {
  var highCardHand: ArrayBuffer[Card] = _
  var pairHand: ArrayBuffer[Card] = _

  override def beforeEach(context: BeforeEach): Unit = {
    highCardHand = ArrayBuffer(
      new Card(new Ace, new Heart),
      new Card(new King, new Diamond),
      new Card(new Jack, new Spade),
      new Card(new Seven, new Club),
      new Card(new Two, new Heart)
    )

    pairHand = ArrayBuffer(
      new Card(new Jack, new Heart),
      new Card(new Jack, new Diamond),
      new Card(new Two, new Spade),
      new Card(new Three, new Club),
      new Card(new Four, new Heart)
    )
  }

  test("isCombination - should accept any hand without combinations") {
    val combination = new HighCard
    assert(combination.isCombination(highCardHand))
  }
  
  test("isCombination - should accept any combination") {
    val combination = new HighCard
    assert(combination.isCombination(pairHand))
  }
}
