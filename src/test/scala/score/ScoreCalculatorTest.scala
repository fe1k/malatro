package score

import deck.cards.Card
import deck.cards.ranks.{Ace, Eight, Four, Jack, King, Nine, Queen, Seven, Six, Ten, Three, Two}
import deck.cards.suits.{Club, Diamond, Heart, Spade}
import jokers.{DeviousJoker, GreedyJoker, Joker}
import pokercombinations.combinations.{Flush, Straight, StraightFlush}
import score.ScoreCalculator.calculateScore

import scala.collection.mutable.ArrayBuffer

class ScoreCalculatorTest extends munit.FunSuite {
  var highCardHand: ArrayBuffer[Card] = _
  var pairHand: ArrayBuffer[Card] = _
  var straightHand: ArrayBuffer[Card] = _
  var flushHand: ArrayBuffer[Card] = _
  var straightFlushHand: ArrayBuffer[Card] = _

  var deviousJoker: DeviousJoker = _
  var greedyJoker: GreedyJoker = _
  var bothJokers: ArrayBuffer[Joker] = _
  var noJokers: ArrayBuffer[Joker] = _

  override def beforeEach(context: BeforeEach): Unit = {
    highCardHand = ArrayBuffer(
      new Card(new Ace, new Heart),
      new Card(new Three, new Diamond),
      new Card(new Queen, new Spade),
      new Card(new Jack, new Club),
      new Card(new Ten, new Heart)
    )

    pairHand = ArrayBuffer(
      new Card(new Ace, new Heart),
      new Card(new Ace, new Diamond),
      new Card(new King, new Spade),
      new Card(new Queen, new Club),
      new Card(new Jack, new Heart)
    )

    straightHand = ArrayBuffer(
      new Card(new Ten, new Heart),
      new Card(new Jack, new Diamond),
      new Card(new Queen, new Spade),
      new Card(new King, new Club),
      new Card(new Ace, new Heart)
    )

    flushHand = ArrayBuffer(
      new Card(new Two, new Diamond),
      new Card(new Four, new Diamond),
      new Card(new Six, new Diamond),
      new Card(new Eight, new Diamond),
      new Card(new Ten, new Diamond)
    )

    straightFlushHand = ArrayBuffer(
      new Card(new Seven, new Diamond),
      new Card(new Eight, new Diamond),
      new Card(new Nine, new Diamond),
      new Card(new Ten, new Diamond),
      new Card(new Jack, new Diamond)
    )

    deviousJoker = new DeviousJoker
    greedyJoker = new GreedyJoker
    bothJokers = ArrayBuffer(deviousJoker, greedyJoker)
    noJokers = ArrayBuffer.empty
  }

  test("calculateScore - should calculate HighCard with no jokers") {
    val score = calculateScore(highCardHand, noJokers)
    // Base: 5 chips, 1 mul
    // Card: 11 chips (Ace)
    // No jokers
    assertEquals(score.chips, 5 + 11)
    assertEquals(score.mult, 1)
    assertEquals(score.result, 16 * 1)
  }

  test("calculateScore - should calculate Pair with GreedyJoker") {
    val score = calculateScore(pairHand, ArrayBuffer(greedyJoker))
    // Base: 10 chips, 2 mult
    // Cards: 11 (Ace) + 11 (Ace) = 22 chips
    // GreedyJoker: +3 mult per Diamond (only one Diamond)
    assertEquals(score.chips, 10 + 22)
    assertEquals(score.mult, 2 + 3)
    assertEquals(score.result, 32 * 5)
  }

  test("calculateScore - should calculate Straight with DeviousJoker") {
    val score = calculateScore(straightHand, ArrayBuffer(deviousJoker))
    // Base: 30 chips, 4 mult
    // Cards: 10 (Ten) + 10 (Jack) + 10 (Queen) + 10 (King) + 11 (Ace) = 51 chips
    // DeviousJoker: +100 chips for Straight
    assertEquals(score.chips, 30 + 51 + 100)
    assertEquals(score.mult, 4)
    assertEquals(score.result, 181 * 4)
  }

  test("calculateScore - should calculate Flush with both jokers") {
    val score = calculateScore(flushHand, bothJokers)
    // Base: 35 chips, 4 mult
    // Cards: 2+4+6+8+10 = 30 chips
    // GreedyJoker: +3 mult per Diamond (5 cards) = 15 mult
    // DeviousJoker: no effect (not Straight)
    assertEquals(score.chips, 35 + 30)
    assertEquals(score.mult, 4 + 15)
    assertEquals(score.result, 65 * 19)
  }

  test("calculateScore - should calculate StraightFlush with both jokers") {
    val score = calculateScore(straightFlushHand, bothJokers)
    // Base: 100 chips, 8 mult
    // Cards: 7+8+9+10+10 = 44 chips
    // GreedyJoker: +3 mult per Diamond (5 cards) = 15 mult
    // DeviousJoker: +100 chips for Straight
    assertEquals(score.chips, 100 + 44 + 100)
    assertEquals(score.mult, 8 + 15)
    assertEquals(score.result, 244 * 23)
  }
}
