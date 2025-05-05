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
    aceOfClubs = new Card(Ace, Club)
    aceOfSpades = new Card(Ace, Spade)
    twoOfClubs = new Card(Two, Club)
    twoOfSpades = new Card(Two, Spade)
    kingOfHearts = new Card(King, Heart)
    queenOfDiamonds = new Card(Queen, Diamond)
    nullCard = null
  }

  test("equals - identical cards should be equal") {
    assertEquals(aceOfClubs, new Card(Ace, Club))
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
    assertEquals(aceOfClubs.getRank, Ace)
    assertEquals(kingOfHearts.getRank, King)
  }

  test("getSuit - should return the correct suit as Suit type") {
    assertEquals(aceOfClubs.getSuit, Club)
    assertEquals(queenOfDiamonds.getSuit, Diamond)
  }
}