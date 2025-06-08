package jokers

import cards.Card
import cards.ranks._
import cards.suits._
import score.Score
import scala.collection.mutable.ArrayBuffer

class EvenStevenTest extends munit.FunSuite {
  var joker: EvenSteven = _
  var highCardTen: ArrayBuffer[Card] = _
  var pairOfTwos: ArrayBuffer[Card] = _
  var fullHouseEightsOverThrees: ArrayBuffer[Card] = _
  var straightAceToFive: ArrayBuffer[Card] = _
  var threeJacks: ArrayBuffer[Card] = _
  var emptyCombination: ArrayBuffer[Card] = _
  var initialScore: Score = _
  var result: Score = _

  override def beforeEach(context: BeforeEach): Unit = {
    joker = new EvenSteven

    highCardTen = ArrayBuffer(new Card(new Ten, new Heart))

    pairOfTwos = ArrayBuffer(
      new Card(new Two, new Heart),
      new Card(new Two, new Diamond)
    )

    fullHouseEightsOverThrees = ArrayBuffer(
      new Card(new Eight, new Heart),
      new Card(new Eight, new Diamond),
      new Card(new Eight, new Spade),
      new Card(new Three, new Club),
      new Card(new Three, new Heart)
    )

    straightAceToFive = ArrayBuffer(
      new Card(new Ace, new Heart),
      new Card(new Two, new Diamond),
      new Card(new Three, new Spade),
      new Card(new Four, new Club),
      new Card(new Five, new Heart)
    )

    threeJacks = ArrayBuffer(
      new Card(new Jack, new Heart),
      new Card(new Jack, new Diamond),
      new Card(new Jack, new Spade)
    )
  }

  /**
  
  test("applyEffect - High Card (10) should add 4 to multiplier") {
    initialScore = Score(5, 1)
    result = joker.applyEffect(highCardTen, initialScore)
    assertEquals(result.mult, 5)
    assertEquals(result.chips, 5)
  }

  test("applyEffect - Pair (2,2) should add 8 to multiplier") {
    initialScore = Score(10, 2)
    result = joker.applyEffect(pairOfTwos, initialScore)
    assertEquals(result.mult, 10)
    assertEquals(result.chips, 10)
  }

  test("applyEffect - Full House (8,8,8,3,3) should add 12 to multiplier") {
    initialScore = Score(40, 4)
    result = joker.applyEffect(fullHouseEightsOverThrees, initialScore)
    assertEquals(result.mult, 20) 
    assertEquals(result.chips, 40)
  }

  test("applyEffect - Straight (A,2,3,4,5) should add 8 to multiplier") {
    initialScore =  Score(30, 4)
    result = joker.applyEffect(straightAceToFive, initialScore)
    assertEquals(result.mult, 12) 
    assertEquals(result.chips, 30)
  }

  test("applyEffect - Played hand without even cards should not add multiplier") {
    initialScore = Score(30, 3)
    result = joker.applyEffect(threeJacks, initialScore)
    assertEquals(result, initialScore)
  }
  */
}