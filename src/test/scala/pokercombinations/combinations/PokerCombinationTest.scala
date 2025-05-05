package pokercombinations.combinations

import munit.FunSuite
import pokercombinations.combinations.{Flush, PokerCombination, Straight, FourOfAKind, HighCard}

class PokerCombinationTest extends FunSuite {
  var combination: PokerCombination = _
  var sameCombination: PokerCombination = _
  var differentCombination: PokerCombination = _
  var nullCombination: PokerCombination = _

  override def beforeEach(context: BeforeEach): Unit = {
    combination = new Flush
    sameCombination = new Flush
    differentCombination = new Straight
    nullCombination = null
  }

  test("equals - identical combinations should be equal") {
    assertEquals(combination, sameCombination)
  }

  test("equals - different combinations should be unequal") {
    assertNotEquals(combination, differentCombination)
  }

  test("equals - should return false when comparing with null") {
    assertNotEquals(combination, nullCombination)
  }

  test("equals - combination should equal itself") {
    assertEquals(combination, combination)
  }

  test("getName - should return correct combination name") {
    assertEquals(combination.getName, "Flush")
  }
}