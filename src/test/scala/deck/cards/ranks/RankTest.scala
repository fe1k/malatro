package deck.cards.ranks

import deck.cards.ranks.{Ace, Rank, Two}
import jokers.{EvenSteven, Joker}
import score.Score

class RankTest extends munit.FunSuite {
  var ace: Rank = _
  var two: Rank = _

  var evenSteven: Joker = _

  var emptyScore: Score = _

  override def beforeEach(context: BeforeEach): Unit = {
    ace = new Ace
    two = new Two

    evenSteven = new EvenSteven

    emptyScore = new Score(0, 0)
  }

  test("value - should return rank's value as Int") {
    assertEquals(ace.value, 11)
  }

  test("order - should return rank's order as Int") {
    assertEquals(ace.order, 1)
  }
  
  test("kind - should return rank's kind (e.g Even, Uneven, Face)"){
    assertEquals(ace.kind, "Uneven")
  }

  test("equals - ranks with same orders should be equal") {
    assertEquals(ace, new Ace)
  }

  test("equals - ranks with different orders should be unequal") {
    assertNotEquals(ace, two)
  }

  test("equals - should return false when comparing with null") {
    assertNotEquals(ace, null)
  }

  test("equals - a rank should be equal to itself") {
    assertEquals(ace, ace)
  }

  test("hashCode - should match order.hashCode") {
    assertEquals(ace.hashCode, ace.order.hashCode)
  }

  test("label - should return rank's label as string") {
    assertEquals(ace.label, "A")
    assertEquals(two.label, "2")
  }

  test("toString - should return same as label") {
    assertEquals(ace.toString, ace.label)
    assertEquals(two.toString, two.label)
  }
}
