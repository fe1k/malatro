package hand.exceptions

import deck.cards.Card
import deck.cards.ranks.{Ace, Two}
import deck.cards.suits.{Diamond, Spade}
import hand.Hand
import hand.exceptions.*
import jokers.{EvenSteven, Joker}
import munit.FunSuite

import scala.collection.mutable.ArrayBuffer

class HandExceptionTest extends FunSuite {
  var aceOfSpades: Card = _
  var twoOfDiamonds: Card = _
  var evenStevenJoker: Joker = _
  var emptyHand: Hand = _
  var fullCardHand: Hand = _
  var fullJokerHand: Hand = _

  override def beforeEach(context: BeforeEach): Unit = {
    aceOfSpades = new Card(new Ace, new Spade)
    twoOfDiamonds = new Card(new Two, new Diamond)
    evenStevenJoker = new EvenSteven

    emptyHand = new Hand(ArrayBuffer[Card](), ArrayBuffer[Joker]())
    fullCardHand = new Hand(ArrayBuffer.fill(8)(aceOfSpades), ArrayBuffer[Joker]())
    fullJokerHand = new Hand(ArrayBuffer[Card](), ArrayBuffer.fill(2)(evenStevenJoker))
  }

  test("addCard - should throw MaxCardsExceededException when hand is full") {
    intercept[MaxCardsExceededException] {
      fullCardHand.addCard(twoOfDiamonds)
    }
  }

  test("addJoker - should throw MaxJokersExceededException when jokers are full") {
    intercept[MaxJokersExceededException] {
      fullJokerHand.addJoker(evenStevenJoker)
    }
  }

  test("removeCard - should throw InvalidCardIndexException for negative index") {
    intercept[InvalidCardIndexException] {
      emptyHand.removeCard(-1)
    }
  }

  test("removeJoker - should throw InvalidJokerIndexException for out-of-bounds index") {
    intercept[InvalidJokerIndexException] {
      emptyHand.removeJoker(0)
    }
  }

  test("playCards - should throw MaxPlayCountExceededException after 3 plays") {
    val hand = new Hand(ArrayBuffer.fill(5)(aceOfSpades), ArrayBuffer[Joker]())
    (1 to 3).foreach(i => hand.playCards(ArrayBuffer(0)))

    intercept[MaxPlayCountExceededException] {
      hand.playCards(ArrayBuffer(0))
    }
  }

  test("discardCards - should throw MaxDiscardCountExceededException after 3 discards") {
    val hand = new Hand(ArrayBuffer.fill(5)(aceOfSpades), ArrayBuffer[Joker]())
    (1 to 3).foreach(i => hand.discardCards(ArrayBuffer(0)))

    intercept[MaxDiscardCountExceededException] {
      hand.discardCards(ArrayBuffer(0))
    }
  }

  test("playCards - should throw TooFewCardsPlayedException for empty index list") {
    intercept[TooFewCardsPlayedException] {
      fullCardHand.playCards(ArrayBuffer())
    }
  }

  test("discardCards - should throw TooFewCardsDiscardedException for empty index list") {
    intercept[TooFewCardsDiscardedException] {
      fullCardHand.discardCards(ArrayBuffer())
    }
  }

  test("playCards - should throw TooManyCardsPlayedException for >5 indexes") {
    intercept[TooManyCardsPlayedException] {
      fullCardHand.playCards(ArrayBuffer(0, 1, 2, 3, 4, 5))
    }
  }

  test("discardCards - should throw TooManyCardsDiscardedException for >5 indexes") {
    intercept[TooManyCardsDiscardedException] {
      fullCardHand.discardCards(ArrayBuffer(0, 1, 2, 3, 4, 5))
    }
  }

  test("playCards - should throw InvalidIndexesException for out-of-range indexes") {
    intercept[InvalidIndexesException] {
      emptyHand.playCards(ArrayBuffer(0, 1))
    }
  }

  test("discardCards - should throw InvalidIndexesException for negative indexes") {
    intercept[InvalidIndexesException] {
      fullCardHand.discardCards(ArrayBuffer(-1, 0))
    }
  }
}