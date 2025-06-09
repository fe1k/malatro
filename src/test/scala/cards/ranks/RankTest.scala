package cards.ranks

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

  test("secondaryOrder - should return None for non-Aces") {
    assertEquals(two.secondaryOrder, None)
  }

  test("secondaryOrder - should return Some(14) for Ace") {
    assertEquals(ace.secondaryOrder, Some(14))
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

  test("applyEffect - should return modified Score when rank triggers Joker's ability") {
    assertEquals(two.applyEffect(emptyScore, evenSteven), new Score(0, 4))
  }

  test("applyEffect - should return unmodified Score when rank doesn't trigger Joker's ability") {
    assertEquals(ace.applyEffect(emptyScore, evenSteven), new Score(0, 0))
  }
}
