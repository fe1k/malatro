package jokers

import cards.Card
import munit.FunSuite
import score.Score

import scala.collection.mutable.ArrayBuffer

class JokerTest extends FunSuite {
  var deviousJoker: Joker = _
  var evenSteven: Joker = _
  var nullJoker: Joker = _

  override def beforeEach(context: BeforeEach): Unit = {
    deviousJoker = new DeviousJoker
    evenSteven = new EvenSteven
    nullJoker = null
  }
  
  test("equals - jokers with same description should be equal") {
    assertEquals(deviousJoker, new DeviousJoker)
  }

  test("equals - jokers with different descriptions should be unequal") {
    assertNotEquals(deviousJoker, evenSteven)
  }

  test("equals - should return false when comparing with null") {
    assertNotEquals(deviousJoker, nullJoker)
  }
  
  test("equals - instance should equal itself") {
    assertEquals(deviousJoker, deviousJoker)
  }
  
  test("getDescription - should return the correct description string") {
    assertEquals(deviousJoker.getDescription,
      "+100 Chips if played hand contains a Straight")
  }
}
