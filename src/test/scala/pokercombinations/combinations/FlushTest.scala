package pokercombinations.combinations

import deck.cards.Card
import deck.cards.ranks.{Ace, Five, Four, Jack, King, Nine, Queen, Seven, Six, Ten, Three, Two}
import deck.cards.suits.{Club, Diamond, Heart, Spade}
import jokers.{DeviousJoker, Joker}
import munit.FunSuite
import score.Score

import scala.collection.mutable.ArrayBuffer

class FlushTest extends munit.FunSuite {
  var validFlush: ArrayBuffer[Card] = _
  var straightFlush: ArrayBuffer[Card] = _
  var fourOfSuit: ArrayBuffer[Card] = _
  var mixedSuits: ArrayBuffer[Card] = _
  
  var deviousJoker: Joker = _

  var combination: PokerCombination = _
  
  var emptyScore: Score = _

  override def beforeEach(context: BeforeEach): Unit = {
    validFlush = ArrayBuffer(
      new Card(new Ace, new Heart),
      new Card(new Three, new Heart),
      new Card(new Five, new Heart),
      new Card(new Seven, new Heart),
      new Card(new Nine, new Heart)
    )

    straightFlush = ArrayBuffer(
      new Card(new Two, new Diamond),
      new Card(new Three, new Diamond),
      new Card(new Four, new Diamond),
      new Card(new Five, new Diamond),
      new Card(new Six, new Diamond)
    )

    fourOfSuit = ArrayBuffer(
      new Card(new King, new Spade),
      new Card(new Two, new Spade),
      new Card(new Five, new Spade),
      new Card(new Seven, new Spade),
      new Card(new Three, new Heart)
    )

    mixedSuits = ArrayBuffer(
      new Card(new Ace, new Heart),
      new Card(new King, new Diamond),
      new Card(new Queen, new Spade),
      new Card(new Jack, new Club),
      new Card(new Ten, new Heart)
    )
    
    deviousJoker = new DeviousJoker

    combination = new Flush
    
    emptyScore = new Score(0,0)
  }

  test("isCombination - should detect five cards of same suit") {
    assert(combination.isCombination(validFlush))
  }

  test("isCombination - should accept straight flush") {
    assert(combination.isCombination(straightFlush))
  }

  test("isCombination - should reject four cards of same suit") {
    assert(!combination.isCombination(fourOfSuit))
  }

  test("isCombination - should reject mixed suits") {
    assert(!combination.isCombination(mixedSuits))
  }

  test("applyEffect - should return as unmodified Score when combination doesn't trigger joker's ability") {
    assertEquals(combination.applyEffect(emptyScore, deviousJoker), new Score(0, 0))
  }

  test("getRelevantCards - should return all cards as relevant and none as extra") {
    val (relevant, extra) = combination.getRelevantCards(validFlush)

    assertEquals(relevant, validFlush)
    assertEquals(extra.size, 0)
  }
}