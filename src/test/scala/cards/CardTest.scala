package cards

import cards.ranks._
import cards.suits._

class CardTest extends munit.FunSuite {
  var aceOfClubs: Card = _
  var aceOfSpades : Card = _
  var twoOfClubs: Card = _
  var twoOfSpades: Card = _

  override def beforeEach(context: BeforeEach): Unit = {
    aceOfClubs = new Card(Ace, Club)
    aceOfSpades = new Card(Ace, Spade)
    twoOfClubs = new Card(Two, Club)
    twoOfSpades = new Card(Two, Spade)
  }

  test("equals - identical cards should be equal"){
    assertEquals(aceOfClubs, new Card(Ace, Club))
  }

  test("equals - different suits should make cards unequal"){
    assertNotEquals(aceOfClubs, aceOfSpades)
  }

  test("equals - different ranks should make cards unequal"){
    assertNotEquals(aceOfClubs, twoOfClubs)
  }

  test("equals - completely different cards should be unequal"){
    assertNotEquals(aceOfClubs, twoOfSpades)
  }

  test("getRank - should return the correct rank as Rank type"){
    assertEquals(aceOfClubs.getRank, Ace)
  }

  test("getSuit - should return the correct suit as Suit type"){
    assertEquals(aceOfClubs.getSuit, Club)
  }
}
