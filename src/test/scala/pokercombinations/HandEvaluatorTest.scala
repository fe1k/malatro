package pokercombinations

import cards.Card
import cards.ranks.{Ace, Eight, Five, Jack, King, Nine, Queen, Seven, Six, Ten, Three}
import cards.suits.{Club, Diamond, Heart, Spade}
import pokercombinations.combinations._
import munit.FunSuite

import scala.collection.mutable.ArrayBuffer

class HandEvaluatorTest extends munit.FunSuite {
  var straightFlushHand: ArrayBuffer[Card] = _
  var fourOfAKindHand: ArrayBuffer[Card] = _
  var fullHouseHand: ArrayBuffer[Card] = _
  var flushHand: ArrayBuffer[Card] = _
  var straightHand: ArrayBuffer[Card] = _
  var highCardHand: ArrayBuffer[Card] = _

  override def beforeEach(context: BeforeEach): Unit = {
    straightFlushHand = ArrayBuffer(
      new Card(Ten, Heart),
      new Card(Jack, Heart),
      new Card(Queen, Heart),
      new Card(King, Heart),
      new Card(Ace, Heart)
    )

    fourOfAKindHand = ArrayBuffer(
      new Card(Ace, Heart),
      new Card(Ace, Diamond),
      new Card(Ace, Spade),
      new Card(Ace, Club),
      new Card(King, Heart)
    )

    fullHouseHand = ArrayBuffer(
      new Card(King, Heart),
      new Card(King, Diamond),
      new Card(King, Spade),
      new Card(Five, Club),
      new Card(Five, Heart)
    )

    flushHand = ArrayBuffer(
      new Card(Ace, Heart),
      new Card(Three, Heart),
      new Card(Five, Heart),
      new Card(Seven, Heart),
      new Card(Nine, Heart)
    )

    straightHand = ArrayBuffer(
      new Card(Six, Heart),
      new Card(Seven, Diamond),
      new Card(Eight, Spade),
      new Card(Nine, Club),
      new Card(Ten, Heart)
    )

    highCardHand = ArrayBuffer(
      new Card(Ace, Heart),
      new Card(King, Diamond),
      new Card(Queen, Spade),
      new Card(Jack, Club),
      new Card(Nine, Heart)
    )
  }

  test("evaluate - should detect Straight Flush as highest combination") {
    val result = HandEvaluator.evaluate(straightFlushHand)
    assertEquals(result, new StraightFlush)
  }

  test("evaluate - should detect Four of a Kind when present") {
    val result = HandEvaluator.evaluate(fourOfAKindHand)
    assertEquals(result, new FourOfAKind)
  }

  test("evaluate - should detect Full House over lower combinations") {
    val result = HandEvaluator.evaluate(fullHouseHand)
    assertEquals(result, new FullHouse)
  }

  test("evaluate - should detect Flush when no higher combination exists") {
    val result = HandEvaluator.evaluate(flushHand)
    assertEquals(result, new Flush)
  }

  test("evaluate - should detect Straight over lower combinations") {
    val result = HandEvaluator.evaluate(straightHand)
    assertEquals(result, new Straight)
  }

  test("evaluate - should default to High Card when no other combination matches") {
    val result = HandEvaluator.evaluate(highCardHand)
    assertEquals(result, new HighCard)
  }
}
