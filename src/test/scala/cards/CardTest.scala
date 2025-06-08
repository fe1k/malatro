package cards

import cards.ranks._
import cards.suits._
import munit.FunSuite

class CardTest extends FunSuite {
  var aceOfClubs: Card = _
  var aceOfSpades: Card = _
  var twoOfClubs: Card = _
  var twoOfSpades: Card = _
  var kingOfHearts: Card = _
  var queenOfDiamonds: Card = _
  var nullCard: Card = _

  override def beforeEach(context: BeforeEach): Unit = {
    aceOfClubs = new Card(new Ace, new Club)
    aceOfSpades = new Card(new Ace, new Spade)
    twoOfClubs = new Card(new Two, new Club)
    twoOfSpades = new Card(new Two, new Spade)
    kingOfHearts = new Card(new King, new Heart)
    queenOfDiamonds = new Card(new Queen, new Diamond)
    nullCard = null
  }

  test("equals - identical cards should be equal") {
    assertEquals(aceOfClubs, new Card(new Ace, new Club))
  }

  test("equals - different suits should make cards unequal") {
    assertNotEquals(aceOfClubs, aceOfSpades)
  }

  test("equals - different ranks should make cards unequal") {
    assertNotEquals(aceOfClubs, twoOfClubs)
  }

  test("equals - completely different cards should be unequal") {
    assertNotEquals(aceOfClubs, twoOfSpades)
  }

  test("equals - should return false when comparing with null") {
    assertNotEquals(aceOfClubs, nullCard)
  }

  test("equals - card should equal itself") {
    assertEquals(aceOfClubs, aceOfClubs)
  }

  test("getRank - should return the correct rank as Rank type") {
    assertEquals(aceOfClubs.rank, new Ace)
    assertEquals(kingOfHearts.rank, new King)
  }

  test("getSuit - should return the correct suit as Suit type") {
    assertEquals(aceOfClubs.suit, new Club)
    assertEquals(queenOfDiamonds.suit, new Diamond)
  }
}