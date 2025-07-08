package pokercombinations.combinations

import deck.cards.Card
import deck.cards.ranks.{Ace, Eight, Five, Four, Jack, King, Nine, Queen, Seven, Six, Ten, Three, Two}
import deck.cards.suits.{Club, Diamond, Heart, Spade}
import jokers.{DeviousJoker, Joker}
import score.Score

import scala.collection.mutable.ArrayBuffer

class StraightTest extends munit.FunSuite {
  var normalStraight: ArrayBuffer[Card] = _
  var aceLowStraight: ArrayBuffer[Card] = _
  var aceHighStraight: ArrayBuffer[Card] = _
  var straightFlush: ArrayBuffer[Card] = _
  var fourCardSequence: ArrayBuffer[Card] = _
  var nonConsecutive: ArrayBuffer[Card] = _

  var deviousJoker: Joker = _
  
  var combination: PokerCombination = _
  
  var emptyScore: Score = _

  override def beforeEach(context: BeforeEach): Unit = {
    normalStraight = ArrayBuffer(
      new Card(new Five, new Heart),
      new Card(new Six, new Diamond),
      new Card(new Seven, new Spade),
      new Card(new Eight, new Club),
      new Card(new Nine, new Heart)
    )

    aceLowStraight = ArrayBuffer(
      new Card(new Ace, new Heart),
      new Card(new Two, new Diamond),
      new Card(new Three, new Spade),
      new Card(new Four, new Club),
      new Card(new Five, new Heart)
    )

    aceHighStraight = ArrayBuffer(
      new Card(new Ten, new Heart),
      new Card(new Jack, new Diamond),
      new Card(new Queen, new Spade),
      new Card(new King, new Club),
      new Card(new Ace, new Heart)
    )

    straightFlush = ArrayBuffer(
      new Card(new Six, new Diamond),
      new Card(new Seven, new Diamond),
      new Card(new Eight, new Diamond),
      new Card(new Nine, new Diamond),
      new Card(new Ten, new Diamond)
    )

    fourCardSequence = ArrayBuffer(
      new Card(new Six, new Heart),
      new Card(new Seven, new Diamond),
      new Card(new Eight, new Spade),
      new Card(new Nine, new Club),
      new Card(new Jack, new Heart)
    )

    nonConsecutive = ArrayBuffer(
      new Card(new Two, new Heart),
      new Card(new Four, new Diamond),
      new Card(new Six, new Spade),
      new Card(new Eight, new Club),
      new Card(new Ten, new Heart)
    )

    deviousJoker = new DeviousJoker
    
    combination = new Straight
    
    emptyScore = new Score(0,0)
  }

  test("isCombination - should detect a regular straight") {
    assert(combination.isCombination(normalStraight))
  }

  test("isCombination - should detect Ace-low straight (A-2-3-4-5)") {
    assert(combination.isCombination(aceLowStraight))
  }

  test("isCombination - should detect Ace-high straight (10-J-Q-K-A)") {
    assert(combination.isCombination(aceHighStraight))
  }

  test("isCombination - should allow straight flush") {
    assert(combination.isCombination(straightFlush))
  }

  test("isCombination - should reject four-card sequence") {
    assert(!combination.isCombination(fourCardSequence))
  }

  test("isCombination - should reject non-consecutive cards") {
    assert(!combination.isCombination(nonConsecutive))
  }

  test("applyEffect - should return a modified Score when combination triggers joker's ability") {
    assertEquals(combination.applyEffect(emptyScore, deviousJoker), new Score(100, 0))
  }

  test("getRelevantCards - should return all cards as relevant and no extra cards") {
    val (relevant, extra) = combination.getRelevantCards(normalStraight)
    assertEquals(relevant, normalStraight)
    assert(extra.isEmpty)
  }
}