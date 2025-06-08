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

    highCardJack = ArrayBuffer(new Card(new Jack, new Heart))

    pairOfQueens = ArrayBuffer(
      new Card(new Queen, new Diamond),
      new Card(new Queen, new Spade)
    )

    threeKings = ArrayBuffer(
      new Card(new King, new Club),
      new Card(new King, new Diamond),
      new Card(new King, new Heart)
    )

    fullHouseJacksOverTwos = ArrayBuffer(
      new Card(new Jack, new Club),
      new Card(new Jack, new Diamond),
      new Card(new Jack, new Spade),
      new Card(new Two, new Heart),
      new Card(new Two, new Diamond)
    )

    straightNoFaces = ArrayBuffer(
      new Card(new Ace, new Heart),
      new Card(new Two, new Diamond),
      new Card(new Three, new Spade),
      new Card(new Four, new Club),
      new Card(new Five, new Heart)
    )
  }
  
  /**
  test("applyEffect - High Card (J) should add 30 chips") {
    initialScore = Score(5, 1)
    result = joker.applyEffect(highCardJack, initialScore)
    assertEquals(result.chips, 35)  // 5 + 30
    assertEquals(result.mult, 1)
  }

  test("applyEffect - Pair (Q,Q) should add 60 chips") {
    initialScore = Score(10, 2)
    result = joker.applyEffect(pairOfQueens, initialScore)
    assertEquals(result.chips, 70)  //
    assertEquals(result.mult, 2)
  }

  test("applyEffect - Three of a Kind (K,K,K) should add 90 chips") {
    initialScore = Score(30, 3)
    result = joker.applyEffect(threeKings, initialScore)
    assertEquals(result.chips, 120)
    assertEquals(result.mult, 3)
  }

  test("applyEffect - Full House (J,J,J,2,2) should add 90 chips") {
    initialScore = Score(40, 4)
    result = joker.applyEffect(fullHouseJacksOverTwos, initialScore)
    assertEquals(result.chips, 130)
    assertEquals(result.mult, 4)
  }

  test("applyEffect - Played hand without face cards should not modify score") {
    initialScore = Score(30, 4)
    result = joker.applyEffect(straightNoFaces, initialScore)
    assertEquals(result, initialScore)
  }
  */
}