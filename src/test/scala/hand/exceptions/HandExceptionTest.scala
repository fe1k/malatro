package hand.exceptions

import cards.Card
import cards.ranks.{Ace, Two}
import cards.suits.{Diamond, Spade}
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
    try {
      fullCardHand.addCard(twoOfDiamonds)
    } catch {
      case e: MaxCardsExceededException =>
        assert(e.getMessage == "A hand cannot have more than 8 cards.")
    }
  }

  test("addJoker - should throw MaxJokersExceededException when jokers are full") {
    try {
      fullJokerHand.addJoker(evenStevenJoker)
    } catch {
      case e: MaxJokersExceededException =>
        assert(e.getMessage == "A hand cannot have more than 2 jokers.")
    }
  }

  test("removeCard - should throw InvalidCardIndexException for negative index") {
    try {
      emptyHand.removeCard(-1)
    } catch {
      case e: InvalidCardIndexException =>
        assert(e.getMessage == "The specified card index is invalid.")
    }
  }

  test("removeJoker - should throw InvalidJokerIndexException for out-of-bounds index") {
    try {
      emptyHand.removeJoker(0)
    } catch {
      case e: InvalidJokerIndexException =>
        assert(e.getMessage == "The specified joker index is invalid.")
    }
  }

  test("playCards - should throw MaxPlayCountExceededException after 3 plays") {
    val hand = new Hand(ArrayBuffer.fill(5)(aceOfSpades), ArrayBuffer[Joker]())
    (1 to 3).foreach(i => hand.playCards(ArrayBuffer(0)))

    try {
      hand.playCards(ArrayBuffer(0))
    } catch {
      case e: MaxPlayCountExceededException =>
        assert(e.getMessage == "You cannot play more than 3 times per hand.")
    }
  }

  test("discardCards - should throw MaxDiscardCountExceededException after 3 discards") {
    val hand = new Hand(ArrayBuffer.fill(5)(aceOfSpades), ArrayBuffer[Joker]())
    (1 to 3).foreach(i => hand.discardCards(ArrayBuffer(0)))

    try {
      hand.discardCards(ArrayBuffer(0))
    } catch {
      case e: MaxDiscardCountExceededException =>
        assert(e.getMessage == "You cannot discard more than 3 times per hand.")
    }
  }

  test("playCards - should throw TooFewCardsPlayedException for empty index list") {
    try {
      emptyHand.playCards(ArrayBuffer())
    } catch {
      case e: TooFewCardsPlayedException =>
        assert(e.getMessage == "You must play at least 1 card.")
    }
  }

  test("discardCards - should throw TooManyCardsDiscardedException for >5 indexes") {
    try {
      fullCardHand.discardCards(ArrayBuffer(0, 1, 2, 3, 4, 5))
    } catch {
      case e: TooManyCardsDiscardedException =>
        assert(e.getMessage == "You cannot discard more than 5 cards at once.")
    }
  }

  test("playCards - should throw InvalidIndexesException for out-of-range indexes") {
    try {
      emptyHand.playCards(ArrayBuffer(0, 1))
    } catch {
      case e: InvalidIndexesException =>
        assert(e.getMessage == "The list of indexes contains at least one out-of-range value.")
    }
  }

  test("discardCards - should throw InvalidIndexesException for negative indexes") {
    try {
      fullCardHand.discardCards(ArrayBuffer(-1, 0))
    } catch {
      case e: InvalidIndexesException =>
        assert(e.getMessage == "The list of indexes contains at least one out-of-range value.")
    }
  }
}