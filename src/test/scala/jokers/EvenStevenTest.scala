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


    highCardTen = ArrayBuffer(Card(Ten, Heart))

    pairOfTwos = ArrayBuffer(
      Card(Two, Heart),
      Card(Two, Diamond)
    )

    fullHouseEightsOverThrees = ArrayBuffer(
      Card(Eight, Heart),
      Card(Eight, Diamond),
      Card(Eight, Spade),
      Card(Three, Club),
      Card(Three, Heart)
    )

    straightAceToFive = ArrayBuffer(
      Card(Ace, Heart),
      Card(Two, Diamond),
      Card(Three, Spade),
      Card(Four, Club),
      Card(Five, Heart)
    )

    threeJacks = ArrayBuffer(
      Card(Jack, Heart),
      Card(Jack, Diamond),
      Card(Jack, Spade)
    )
  }

  test("applyEffect - High Card (10) should add 4 to multiplier") {
    initialScore = Score(5, 1)
    result = joker.applyEffect(highCardTen, initialScore)
    assertEquals(result.getMult, 5)
    assertEquals(result.getChips, 5)
  }

  test("applyEffect - Pair (2,2) should add 8 to multiplier") {
    initialScore = Score(10, 2)
    result = joker.applyEffect(pairOfTwos, initialScore)
    assertEquals(result.getMult, 10)
    assertEquals(result.getChips, 10)
  }

  test("applyEffect - Full House (8,8,8,3,3) should add 12 to multiplier") {
    initialScore = Score(40, 4)
    result = joker.applyEffect(fullHouseEightsOverThrees, initialScore)
    assertEquals(result.getMult, 20) 
    assertEquals(result.getChips, 40)
  }

  test("applyEffect - Straight (A,2,3,4,5) should add 8 to multiplier") {
    initialScore =  Score(30, 4)
    result = joker.applyEffect(straightAceToFive, initialScore)
    assertEquals(result.getMult, 12) 
    assertEquals(result.getChips, 30)
  }

  test("applyEffect - Played hand without even cards should not add multiplier") {
    initialScore = Score(30, 3)
    result = joker.applyEffect(threeJacks, initialScore)
    assertEquals(result, initialScore)
  }
}