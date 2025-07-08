package pokercombinations.combinations

import deck.cards.Card
import deck.cards.ranks.{Ace, Eight, Five, Four, Jack, King, Nine, Queen, Seven, Six, Ten, Three, Two}
import deck.cards.suits.{Club, Diamond, Heart, Spade}
import jokers.{DeviousJoker, Joker}
import score.Score

import scala.collection.mutable.ArrayBuffer

class StraightFlushTest extends munit.FunSuite {
  var royalFlush: ArrayBuffer[Card] = _
  var straightFlush: ArrayBuffer[Card] = _
  var lowStraightFlush: ArrayBuffer[Card] = _
  var straightNonFlush: ArrayBuffer[Card] = _
  var flushNonStraight: ArrayBuffer[Card] = _
  
  var deviousJoker: Joker = _

  var combination: PokerCombination = _
  
  var emptyScore: Score = _
  
  override def beforeEach(context: BeforeEach): Unit = {
    royalFlush = ArrayBuffer(
      new Card(new Ten, new Heart),
      new Card(new Jack, new Heart),
      new Card(new Queen, new Heart),
      new Card(new King, new Heart),
      new Card(new Ace, new Heart)
    )

    straightFlush = ArrayBuffer(
      new Card(new Five, new Diamond),
      new Card(new Six, new Diamond),
      new Card(new Seven, new Diamond),
      new Card(new Eight, new Diamond),
      new Card(new Nine, new Diamond)
    )

    lowStraightFlush = ArrayBuffer(
      new Card(new Ace, new Spade),
      new Card(new Two, new Spade),
      new Card(new Three, new Spade),
      new Card(new Four, new Spade),
      new Card(new Five, new Spade)
    )

    straightNonFlush = ArrayBuffer(
      new Card(new Six, new Club),
      new Card(new Seven, new Heart),
      new Card(new Eight, new Spade),
      new Card(new Nine, new Diamond),
      new Card(new Ten, new Heart)
    )

    flushNonStraight = ArrayBuffer(
      new Card(new Five, new Diamond),
      new Card(new Seven, new Diamond),
      new Card(new Nine, new Diamond),
      new Card(new Jack, new Diamond),
      new Card(new King, new Diamond)
    )
    
    deviousJoker = new DeviousJoker

    combination = new StraightFlush
    
    emptyScore = new Score(0,0)
  }

  test("isCombination - Royal Flush should be valid") {
    assert(combination.isCombination(royalFlush))
  }

  test("isCombination - Normal Straight Flush should be valid") {
    assert(combination.isCombination(straightFlush))
  }

  test("isCombination - StraightFlush with Ace should be valid") {
    assert(combination.isCombination(lowStraightFlush))
  }

  test("isCombination - Straight but not Flush should be invalid") {
    assert(!combination.isCombination(straightNonFlush))
  }

  test("isCombination - Flush but not Straight should be invalid") {
    assert(!combination.isCombination(flushNonStraight))
  }

  test("applyEffect - should return a modified Score when combination triggers joker's ability") {
    assertEquals(combination.applyEffect(emptyScore, deviousJoker), new Score(100, 0))
  }

  test("getRelevantCards - should return all cards and empty buffer") {
    val (relevant, remaining) = combination.getRelevantCards(royalFlush)
    assertEquals(relevant, royalFlush)
    assert(remaining.isEmpty)
  }
}