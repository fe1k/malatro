package pokercombinations.combinations

import deck.cards.Card
import deck.cards.ranks.{Ace, Eight, Jack, King, Nine, Queen}
import deck.cards.suits.{Club, Diamond, Heart, Spade}
import jokers.{DeviousJoker, Joker}
import score.Score

import scala.collection.mutable.ArrayBuffer

class PairTest extends munit.FunSuite {
  var validPair: ArrayBuffer[Card] = _
  var twoPair: ArrayBuffer[Card] = _
  var threeOfAKind: ArrayBuffer[Card] = _

  var deviousJoker: Joker = _
  
  var combination: PokerCombination = _
  
  var emptyScore: Score = _

  override def beforeEach(context: BeforeEach): Unit = {
    validPair = ArrayBuffer(
      new Card(new Ace, new Heart),
      new Card(new King, new Spade),
      new Card(new Ace, new Diamond),
      new Card(new Queen, new Club),
      new Card(new Jack, new Heart)
    )

    twoPair = ArrayBuffer(
      new Card(new King, new Heart),
      new Card(new King, new Diamond),
      new Card(new Queen, new Spade),
      new Card(new Queen, new Club),
      new Card(new Jack, new Heart)
    )

    threeOfAKind = ArrayBuffer(
      new Card(new Jack, new Heart),
      new Card(new Jack, new Diamond),
      new Card(new Jack, new Spade),
      new Card(new Nine, new Club),
      new Card(new Eight, new Heart)
    )
    
    deviousJoker = new DeviousJoker

    combination = new Pair
    
    emptyScore = new Score(0,0)
  }

  test("isCombination - should detect exactly one pair") {
    assert(combination.isCombination(validPair))
  }

  test("isCombination - should reject two pair") {
    assert(combination.isCombination(twoPair))
  }

  test("isCombination - should reject other hands") {
    assert(!combination.isCombination(threeOfAKind))
  }

  test("applyEffect - should return as unmodified Score when combination doesn't trigger joker's ability") {
    assertEquals(combination.applyEffect(emptyScore, deviousJoker), new Score(0, 0))
  }

  test("getRelevantCards - should extract correct pair and remaining cards") {
    val (relevant, extra) = combination.getRelevantCards(validPair)

    assertEquals(relevant.size, 2)
    assert(relevant.forall(_.rank == new Ace))
    assertEquals(extra.size, 3)
    assert(extra.forall(_.rank != new Ace))
  }
}