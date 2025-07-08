package pokercombinations.combinations

import deck.cards.Card
import deck.cards.ranks.{Ace, Four, Jack, King, Seven, Three, Two}
import deck.cards.suits.{Club, Diamond, Heart, Spade}
import jokers.{DeviousJoker, Joker}
import score.Score

import scala.collection.mutable.ArrayBuffer

class HighCardTest extends munit.FunSuite {
  var highCardHand: ArrayBuffer[Card] = _
  var pairHand: ArrayBuffer[Card] = _

  var deviousJoker: Joker = _
  
  var combination: PokerCombination = _
  
  var emptyScore: Score = _

  override def beforeEach(context: BeforeEach): Unit = {
    highCardHand = ArrayBuffer(
      new Card(new King, new Diamond),
      new Card(new Ace, new Heart),
      new Card(new Jack, new Spade),
      new Card(new Seven, new Club),
      new Card(new Two, new Heart)
    )

    pairHand = ArrayBuffer(
      new Card(new Jack, new Heart),
      new Card(new Jack, new Diamond),
      new Card(new Two, new Spade),
      new Card(new Three, new Club),
      new Card(new Four, new Heart)
    )
    
    deviousJoker = new DeviousJoker

    combination = new HighCard
    
    emptyScore = new Score(0,0)
  }

  test("isCombination - should accept any hand without combinations") {
    assert(combination.isCombination(highCardHand))
  }
  
  test("isCombination - should accept any combination") {
    assert(combination.isCombination(pairHand))
  }

  test("applyEffect - should return as unmodified Score when combination doesn't trigger joker's ability") {
    assertEquals(combination.applyEffect(emptyScore, deviousJoker), new Score(0, 0))
  }

  test("getRelevantCards - should identify highest card as relevant") {
    val (relevant, extra) = combination.getRelevantCards(highCardHand)

    assertEquals(relevant.size, 1)
    assertEquals(relevant.head.rank, new Ace)
    assertEquals(extra.size, 4)
    assert(!extra.exists(_.rank == new Ace))
  }

  test("getRelevantCards - should return empty buffers if input is empty") {
    val emptyHand: ArrayBuffer[Card] = ArrayBuffer()
    val (relevant, extra) = combination.getRelevantCards(emptyHand)

    assert(relevant.isEmpty)
    assert(extra.isEmpty)
  }
}
