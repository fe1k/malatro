package pokercombinations.combinations

import jokers.{DeviousJoker, GreedyJoker, Joker}
import munit.FunSuite
import pokercombinations.combinations.{Flush, FourOfAKind, HighCard, PokerCombination, Straight}
import score.Score

class PokerCombinationTest extends FunSuite {
  var combination: PokerCombination = _
  var sameCombination: PokerCombination = _
  var differentCombination: PokerCombination = _
  var nullCombination: PokerCombination = _
  
  var deviousJoker: Joker = _
  
  var emptyScore: Score = _

  override def beforeEach(context: BeforeEach): Unit = {
    combination = new Flush
    sameCombination = new Flush
    differentCombination = new Straight
    nullCombination = null
    
    deviousJoker = new DeviousJoker
    
    emptyScore = new Score(0, 0)
  }

  test("name - should return correct combination name as String") {
    assertEquals(combination.name, "Flush")
  }
  
  test("baseScore - should return correct base score as Score") {
    assertEquals(combination.baseScore, new Score(35, 4))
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

  test("applyEffect - should return modified Score when combination triggers Joker's ability") {
    assertEquals(differentCombination.applyEffect(emptyScore, deviousJoker), new Score(100, 0))
  }

  test("applyEffect - should return unmodified Score when combination doesn't trigger Joker's ability") {
    assertEquals(combination.applyEffect(emptyScore, deviousJoker), new Score(0, 0))
  }
}