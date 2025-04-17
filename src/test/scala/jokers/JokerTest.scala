package jokers

class JokerTest extends munit.FunSuite {
  var joker: Joker = _
  var differentJoker: Joker = _

  override def beforeEach(context: BeforeEach): Unit = {
    joker = new DeviousJoker
    differentJoker = new EvenSteven
  }
  
  test("equals - jokers with same description should be equal"){
    assertEquals(joker, new DeviousJoker)
  }
  
  test("equals - jokers with different description should be unequal"){
    assertNotEquals(joker, differentJoker)
  }

  test("getDescription - should return the correct description as String"){
    assertEquals(joker.getDescription,
      "+100 Chips if played hand contains a Straight")
  }
}
