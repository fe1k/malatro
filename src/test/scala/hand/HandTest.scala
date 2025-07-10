package hand

import deck.cards.Card
import deck.cards.ranks.{Ace, Four, King, Three, Two}
import deck.cards.suits.{Club, Diamond, Heart, Spade}
import jokers.{DeviousJoker, EvenSteven, Joker}
import munit.FunSuite

import scala.collection.mutable.ArrayBuffer

class HandTest extends FunSuite {
  var aceOfSpades: Card = _
  var twoOfDiamonds: Card = _
  var threeOfHearts: Card = _
  var kingOfClubs: Card = _
  var fourOfSpades: Card = _
  var deviousJoker: Joker = _
  var evenSteven: Joker = _
  var handWithAceAndDevious: Hand = _
  var handWithTwoAndDevious: Hand = _
  var handWithAceAndEvenSteven: Hand = _
  var handWithTwoAndEvenSteven: Hand = _
  var handWithThreeCards: Hand = _
  var emptyHand: Hand = _
  var fullCardHand: Hand = _
  var fullJokerHand: Hand = _

  override def beforeEach(context: BeforeEach): Unit = {
    aceOfSpades = new Card(new Ace, new Spade)
    twoOfDiamonds = new Card(new Two, new Diamond)
    threeOfHearts = new Card(new Three, new Heart)
    kingOfClubs = new Card(new King, new Club)
    fourOfSpades = new Card(new Four, new Spade)
    deviousJoker = new DeviousJoker
    evenSteven = new EvenSteven

    handWithAceAndDevious = new Hand(
      ArrayBuffer[Card](aceOfSpades),
      ArrayBuffer[Joker](deviousJoker)
    )

    handWithTwoAndDevious = new Hand(
      ArrayBuffer[Card](twoOfDiamonds),
      ArrayBuffer[Joker](deviousJoker)
    )

    handWithAceAndEvenSteven = new Hand(
      ArrayBuffer[Card](aceOfSpades),
      ArrayBuffer[Joker](evenSteven)
    )

    handWithTwoAndEvenSteven = new Hand(
      ArrayBuffer[Card](twoOfDiamonds),
      ArrayBuffer[Joker](evenSteven)
    )

    handWithThreeCards = new Hand(
      ArrayBuffer[Card](aceOfSpades, twoOfDiamonds, threeOfHearts),
      ArrayBuffer[Joker]()
    )

    emptyHand = new Hand(ArrayBuffer[Card](), ArrayBuffer[Joker]())
    fullCardHand = new Hand(ArrayBuffer.fill(8)(aceOfSpades), ArrayBuffer[Joker]())
    fullJokerHand = new Hand(ArrayBuffer[Card](), ArrayBuffer.fill(2)(deviousJoker))
  }

  test("equals - hands with same cards and jokers should be equal") {
    assertEquals(
      handWithAceAndDevious,
      new Hand(
        ArrayBuffer[Card](aceOfSpades),
        ArrayBuffer[Joker](deviousJoker)
      )
    )
  }

  test("equals - hands with same jokers but different cards should be unequal") {
    assertNotEquals(handWithAceAndDevious, handWithTwoAndDevious)
  }

  test("equals - hands with same cards but different jokers should be unequal") {
    assertNotEquals(handWithAceAndDevious, handWithAceAndEvenSteven)
  }

  test("equals - completely different hands should be unequal") {
    assertNotEquals(handWithAceAndDevious, handWithTwoAndEvenSteven)
  }

  test("equals - should return false when comparing with null") {
    assertNotEquals(handWithAceAndDevious, null)
  }

  test("cards - should return correct cards collection") {
    assertEquals(handWithThreeCards.cards.size, 3)
    assert(handWithThreeCards.cards.contains(aceOfSpades))
  }

  test("jokers - should return correct jokers collection") {
    assertEquals(handWithAceAndDevious.jokers.size, 1)
    assert(handWithAceAndDevious.jokers.contains(deviousJoker))
  }

  test("maxCards - should return correct maximum capacity of cards as Int") {
    assertEquals(handWithAceAndDevious.maxCards, 8)
  }

  test("maxJokers - should return correct maximum capacity of jokers as Int") {
    assertEquals(handWithAceAndDevious.maxJokers, 2)
  }

  test("maxPlays - should return correct maximum capacity of plays as Int") {
    assertEquals(handWithAceAndDevious.maxPlays, 3)
  }

  test("maxDiscards - should return correct maximum capacity of discards as Int") {
    assertEquals(handWithAceAndDevious.maxDiscards, 3)
  }

  test("playCount - should be 0 if a combination hasn't been played") {
    assertEquals(handWithAceAndDevious.playCount, 0)
  }

  test("playCount - should update if a combination is played") {
    handWithAceAndDevious.playCards(ArrayBuffer[Int](0))
    assertEquals(handWithAceAndDevious.playCount, 1)
  }

  test("discardCount - should be 0 if a discard hasn't been done") {
    assertEquals(handWithAceAndDevious.discardCount, 0)
  }

  test("discardCount - should update if a discard is done") {
    handWithAceAndDevious.discardCards(ArrayBuffer[Int](0))
    assertEquals(handWithAceAndDevious.discardCount, 1)
  }

  test("playCount_= - should set play count correctly") {
    handWithAceAndDevious.playCount_=(2)
    assertEquals(handWithAceAndDevious.playCount, 2)
  }

  test("discardCount_= - should set discard count correctly") {
    handWithAceAndDevious.discardCount_=(1)
    assertEquals(handWithAceAndDevious.discardCount, 1)
  }

  test("cards= - should set a new ArrayBuffer of cards correctly") {
    handWithAceAndDevious.cards = ArrayBuffer[Card](twoOfDiamonds)
    assertEquals(handWithAceAndDevious.cards, ArrayBuffer[Card](new Card(new Two, new Diamond)))
  }

  test("jokers= - should set a new ArrayBuffer of jokers correctly") {
    handWithAceAndDevious.jokers = ArrayBuffer[Joker](evenSteven)
    assertEquals(handWithAceAndDevious.jokers, ArrayBuffer[Joker](new EvenSteven))
  }

  test("addCard - should add a card to the hand") {
    handWithAceAndDevious.addCard(threeOfHearts)
    assert(handWithAceAndDevious.cards.contains(threeOfHearts))
    assertEquals(handWithAceAndDevious.cards.size, 2)
  }

  test("addCard - should add multiple cards correctly") {
    emptyHand.addCard(aceOfSpades)
    emptyHand.addCard(twoOfDiamonds)
    assertEquals(emptyHand.cards.size, 2)
  }

  test("removeCard - should remove a card at given index") {
    handWithAceAndDevious.removeCard(0)
    assertEquals(handWithAceAndDevious.cards.size, 0)
  }

  test("removeCard - should maintain order after removal") {
    handWithThreeCards.removeCard(1)
    assertEquals(handWithThreeCards.cards, ArrayBuffer(aceOfSpades, threeOfHearts))
  }

  test("addJoker - should add a joker to the hand") {
    handWithAceAndDevious.addJoker(evenSteven)
    assert(handWithAceAndDevious.jokers.contains(evenSteven))
    assertEquals(handWithAceAndDevious.jokers.size, 2)
  }

  test("removeJoker - should remove a joker at given index") {
    handWithAceAndDevious.removeJoker(0)
    assertEquals(handWithAceAndDevious.jokers.size, 0)
  }

  test("playCards - should remove and return cards at given indexes") {
    val played = handWithThreeCards.playCards(ArrayBuffer(0, 2))
    assertEquals(played, ArrayBuffer[Card](aceOfSpades, threeOfHearts))
    assertEquals(handWithThreeCards.cards.size, 1)
    assertEquals(handWithThreeCards.cards.head, twoOfDiamonds)
  }

  test("playCards - should handle out-of-order indexes") {
    val played = handWithThreeCards.playCards(ArrayBuffer(2, 0))
    assertEquals(played, ArrayBuffer[Card](aceOfSpades, threeOfHearts))
  }

  test("playCards - should work with single index") {
    val played = handWithThreeCards.playCards(ArrayBuffer(1))
    assertEquals(played, ArrayBuffer[Card](twoOfDiamonds))
  }

  test("sortByRank - should sort cards descending by rank order") {
    val hand = new Hand(ArrayBuffer(threeOfHearts, aceOfSpades, twoOfDiamonds), ArrayBuffer())
    hand.sortByRank()
    assertEquals(hand.cards.map(_.rank.order), ArrayBuffer(threeOfHearts.rank.order, twoOfDiamonds.rank.order, aceOfSpades.rank.order))
  }

  test("sortBySuit - should sort cards by suit then descending rank") {
    val c1 = new Card(new Two, new Heart)
    val c2 = new Card(new King, new Club)
    val c3 = new Card(new Three, new Heart)
    val hand = new Hand(ArrayBuffer(c1, c2, c3), ArrayBuffer())
    hand.sortBySuit()
    assertEquals(hand.cards, ArrayBuffer(c2, c3, c1))
  }
}