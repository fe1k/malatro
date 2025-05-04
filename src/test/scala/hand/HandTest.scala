package hand

import cards.Card
import cards.ranks.{Ace, Three, Two}
import cards.suits.{Diamond, Heart, Spade}
import jokers.{DeviousJoker, EvenSteven, Joker}

import scala.collection.mutable.ArrayBuffer

class HandTest extends munit.FunSuite {
  var aceOfSpades: Card = _
  var twoOfDiamonds: Card = _
  var threeOfHearts: Card = _
  var deviousJoker: Joker = _
  var evenSteven: Joker = _
  var handWithAceAndDevious: Hand = _
  var handWithTwoAndDevious: Hand = _
  var handWithAceAndEvenSteven: Hand = _
  var handWithTwoAndEvenSteven: Hand = _
  var handWithThreeCards: Hand = _


  override def beforeEach(context: BeforeEach): Unit = {
    aceOfSpades = new Card(Ace, Spade)
    twoOfDiamonds = new Card(Two, Diamond)
    threeOfHearts = new Card(Three, Heart)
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
      ArrayBuffer[Card](aceOfSpades),
      ArrayBuffer[Joker](evenSteven)
    )

    handWithThreeCards = new Hand(
      ArrayBuffer[Card](aceOfSpades, twoOfDiamonds, threeOfHearts),
      ArrayBuffer[Joker]()
    )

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

  test("addCard - should add a card to the hand") {
    handWithAceAndDevious.addCard(threeOfHearts)
    assert(handWithAceAndDevious.cards.contains(threeOfHearts))
    assertEquals(handWithAceAndDevious.cards.size, 2)
  }

  test("removeCard - should remove a card at given index") {
    handWithAceAndDevious.removeCard(0)
    assertEquals(handWithAceAndDevious.cards.size, 0)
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

  test("playCards - should remove and return cards at given indices") {
    val played = handWithThreeCards.playCards(ArrayBuffer(0, 2))
    assertEquals(played, ArrayBuffer[Card](aceOfSpades, threeOfHearts))
    assertEquals(handWithThreeCards.cards.size, 1)
    assertEquals(handWithThreeCards.cards.head, twoOfDiamonds)
  }
}