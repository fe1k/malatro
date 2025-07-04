package pokercombinations

import deck.cards.Card
import deck.cards.ranks.{Ace, Eight, Five, Jack, King, Nine, Queen, Seven, Six, Ten, Three}
import deck.cards.suits.{Club, Diamond, Heart, Spade}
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
      new Card(new Ten, new Heart),
      new Card(new Jack, new Heart),
      new Card(new Queen, new Heart),
      new Card(new King, new Heart),
      new Card(new Ace, new Heart)
    )

    fourOfAKindHand = ArrayBuffer(
      new Card(new Ace, new Heart),
      new Card(new Ace, new Diamond),
      new Card(new Ace, new Spade),
      new Card(new Ace, new Club),
      new Card(new King, new Heart)
    )

    fullHouseHand = ArrayBuffer(
      new Card(new King, new Heart),
      new Card(new King, new Diamond),
      new Card(new King, new Spade),
      new Card(new Five, new Club),
      new Card(new Five, new Heart)
    )

    flushHand = ArrayBuffer(
      new Card(new Ace, new Heart),
      new Card(new Three, new Heart),
      new Card(new Five, new Heart),
      new Card(new Seven, new Heart),
      new Card(new Nine, new Heart)
    )

    straightHand = ArrayBuffer(
      new Card(new Six, new Heart),
      new Card(new Seven, new Diamond),
      new Card(new Eight, new Spade),
      new Card(new Nine, new Club),
      new Card(new Ten, new Heart)
    )

    highCardHand = ArrayBuffer(
      new Card(new Ace, new Heart),
      new Card(new King, new Diamond),
      new Card(new Queen, new Spade),
      new Card(new Jack, new Club),
      new Card(new Nine, new Heart)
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
