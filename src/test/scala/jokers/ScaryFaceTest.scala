package jokers

import cards.Card
import cards.ranks._
import cards.suits._
import score.Score
import scala.collection.mutable.ArrayBuffer

class ScaryFaceTest extends munit.FunSuite {
  var joker: ScaryFace = _
  var highCardJack: ArrayBuffer[Card] = _
  var pairOfQueens: ArrayBuffer[Card] = _
  var threeKings: ArrayBuffer[Card] = _
  var fullHouseJacksOverTwos: ArrayBuffer[Card] = _
  var straightNoFaces: ArrayBuffer[Card] = _
  var initialScore: Score = _
  var result: Score = _

  override def beforeEach(context: BeforeEach): Unit = {
    joker = new ScaryFace
    
    highCardJack = ArrayBuffer(Card(Jack, Heart))
    
    pairOfQueens = ArrayBuffer(
      Card(Queen, Diamond),
      Card(Queen, Spade)
    )
    
    threeKings = ArrayBuffer(
      Card(King, Club),
      Card(King, Diamond),
      Card(King, Heart)
    )
    
    fullHouseJacksOverTwos = ArrayBuffer(
      Card(Jack, Club),
      Card(Jack, Diamond),
      Card(Jack, Spade),
      Card(Two, Heart),
      Card(Two, Diamond)
    )
    
    straightNoFaces = ArrayBuffer(
      Card(Ace, Heart),
      Card(Two, Diamond),
      Card(Three, Spade),
      Card(Four, Club),
      Card(Five, Heart)
    )
  }

  test("applyEffect - High Card (J) should add 30 chips") {
    initialScore = Score(5, 1)
    result = joker.applyEffect(highCardJack, initialScore)
    assertEquals(result.getChips, 35)  // 5 + 30
    assertEquals(result.getMult, 1)
  }

  test("applyEffect - Pair (Q,Q) should add 60 chips") {
    initialScore = Score(10, 2)
    result = joker.applyEffect(pairOfQueens, initialScore)
    assertEquals(result.getChips, 70)  //
    assertEquals(result.getMult, 2)
  }

  test("applyEffect - Three of a Kind (K,K,K) should add 90 chips") {
    initialScore = Score(30, 3)
    result = joker.applyEffect(threeKings, initialScore)
    assertEquals(result.getChips, 120)
    assertEquals(result.getMult, 3)
  }

  test("applyEffect - Full House (J,J,J,2,2) should add 90 chips") {
    initialScore = Score(40, 4)
    result = joker.applyEffect(fullHouseJacksOverTwos, initialScore)
    assertEquals(result.getChips, 130)
    assertEquals(result.getMult, 4)
  }

  test("applyEffect - Played hand without face cards should not modify score") {
    initialScore = Score(30, 4)
    result = joker.applyEffect(straightNoFaces, initialScore)
    assertEquals(result, initialScore)
  }
}