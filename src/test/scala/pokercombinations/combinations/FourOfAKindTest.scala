package pokercombinations.combinations

import deck.cards.Card
import deck.cards.ranks.{Ace, Five, King, Queen, Seven}
import deck.cards.suits.{Club, Diamond, Heart, Spade}
import jokers.{DeviousJoker, Joker}
import score.Score

import scala.collection.mutable.ArrayBuffer

class FourOfAKindTest extends munit.FunSuite {
  var validFourOfAKind: ArrayBuffer[Card] = _
  var invalidFourOfAKind: ArrayBuffer[Card] = _
  
  var deviousJoker: Joker = _
  
  var combination: PokerCombination = _
  
  var emptyScore: Score = _

  override def beforeEach(context: BeforeEach): Unit = {
    validFourOfAKind = ArrayBuffer(
      new Card(new Ace, new Heart),
      new Card(new Ace, new Diamond),
      new Card(new Ace, new Spade),
      new Card(new Ace, new Club),
      new Card(new King, new Heart)
    )

    invalidFourOfAKind = ArrayBuffer(
      new Card(new Queen, new Heart),
      new Card(new Queen, new Diamond),
      new Card(new Queen, new Spade),
      new Card(new Five, new Club),
      new Card(new Seven, new Heart)
    )
    
    deviousJoker = new DeviousJoker
    
    combination = new FourOfAKind
    
    emptyScore = new Score(0,0)
  }

  test("isCombination - should detect four cards of same rank") {
    assert(combination.isCombination(validFourOfAKind))
  }

  test("isCombination - should reject other combinations") {
    assert(!combination.isCombination(invalidFourOfAKind))
  }

  test("applyEffect - should return as unmodified Score when combination doesn't trigger joker's ability") {
    assertEquals(combination.applyEffect(emptyScore, deviousJoker), new Score(0, 0))
  }

  test("getRelevantCards - should extract 4 cards of same rank as relevant") {
    val (relevant, extra) = combination.getRelevantCards(validFourOfAKind)

    assertEquals(relevant.size, 4)
    assert(relevant.forall(_.rank == new Ace))
    assertEquals(extra.size, 1)
    assertEquals(extra.head.rank, new King)
  }
}