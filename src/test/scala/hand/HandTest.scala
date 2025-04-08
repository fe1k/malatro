package hand

import cards.Card
import cards.ranks.{Ace, Two}
import cards.suits.{Diamond, Spade}
import jokers.{DeviousJoker, EvenSteven, Joker}

import scala.collection.mutable.ArrayBuffer

class HandTest extends munit.FunSuite {
  var aceOfSpades: Card = _
  var twoOfDiamonds: Card = _
  var deviousJoker: Joker = _
  var evenSteven: Joker = _
  var handWithAceAndDevious: Hand = _
  var handWithTwoAndDevious: Hand = _
  var handWithAceAndEvenSteven: Hand = _
  var handWithTwoAndEvenSteven: Hand = _

  override def beforeEach(context: BeforeEach): Unit = {
    aceOfSpades = new Card(Ace, Spade)
    twoOfDiamonds = new Card(Two, Diamond)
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
}