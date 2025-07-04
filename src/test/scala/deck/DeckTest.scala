package deck

import cards.ranks._
import cards.suits._
import deck.cards.Card
import scala.collection.mutable.ArrayBuffer
import scala.util.Random
import munit.FunSuite

class DeckTest extends FunSuite {
  var deck: Deck = _
  var seededDeck: Deck = _
  var fullDeckCards: ArrayBuffer[Card] = _
  var expectedShuffledDeck: ArrayBuffer[Card] = _

  override def beforeEach(context: BeforeEach): Unit = {
    deck = new Deck(Random)
    seededDeck = new Deck(new Random(42))

    fullDeckCards = ArrayBuffer[Card]()
    val suits = ArrayBuffer(new Heart, new Diamond, new Club, new Spade)
    val ranks = ArrayBuffer[Rank](
      new Ace, new Two, new Three, new Four, new Five, new Six, new Seven,
      new Eight, new Nine, new Ten, new Jack, new Queen, new King
    )

    for (suit <- suits) {
      for (rank <- ranks) {
        fullDeckCards += new Card(rank, suit)
      }
    }

    expectedShuffledDeck = fullDeckCards.clone()
    new Random(42).shuffle(expectedShuffledDeck)
  }

  test("remainingCards - should return 52 for a new deck") {
    assertEquals(deck.remainingCards, 52)
  }

  test("remainingCards - should decrease after drawing cards") {
    deck.drawCards(5)
    assertEquals(deck.remainingCards, 47)
    deck.drawCards(10)
    assertEquals(deck.remainingCards, 37)
  }

  test("remainingCards - should return 0 after drawing all cards") {
    deck.drawCards(52)
    assertEquals(deck.remainingCards, 0)
  }

  test("drawCards - should return correct number of cards") {
    assertEquals(deck.drawCards(5).size, 5)
    assertEquals(deck.drawCards(10).size, 10)
  }

  test("drawCards - should return all remaining cards when requesting more than available") {
    deck.drawCards(50)
    assertEquals(deck.drawCards(10).size, 2)
    assertEquals(deck.remainingCards, 0)
  }

  test("drawCards - should return empty array when deck is empty") {
    deck.drawCards(52)
    assertEquals(deck.drawCards(1).size, 0)
  }

  test("drawCards - should remove cards from deck") {
    val drawn = deck.drawCards(5)
    assertEquals(deck.remainingCards, 47)
    drawn.foreach { card =>
      assertNotEquals(deck.cards.contains(card), true)
    }
  }

  test("drawCards - with fixed seed should produce predictable results") {
    assertEquals(seededDeck.drawCards(5), expectedShuffledDeck.takeRight(5).reverse)
    assertEquals(seededDeck.remainingCards, 47)

    assertEquals(seededDeck.drawCards(5), expectedShuffledDeck.dropRight(5).takeRight(5).reverse)
    assertEquals(seededDeck.remainingCards, 42)
  }

  test("initializeDeck - should contain all standard cards") {
    assertEquals(deck.cards.toSet, fullDeckCards.toSet)
  }

  test("initializeDeck - with fixed seed should produce predictable order") {
    assertEquals(seededDeck.cards, expectedShuffledDeck)
  }

  test("multiple draws - should return different cards each time") {
    val firstDraw = deck.drawCards(5)
    val secondDraw = deck.drawCards(5)
    firstDraw.foreach { card =>
      assertNotEquals(secondDraw.contains(card), true)
    }
  }

  test("complete draw - should return all cards exactly once") {
    val allDrawn = ArrayBuffer[Card]()
    while (deck.remainingCards > 0) {
      allDrawn ++= deck.drawCards(10)
    }
    assertEquals(allDrawn.toSet, fullDeckCards.toSet)
  }
}
