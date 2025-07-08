package pokercombinations.combinations

import deck.cards.Card
import deck.cards.ranks.{Ace, Five, King, Queen, Seven, Ten}
import deck.cards.suits.{Club, Diamond, Heart, Spade}
import jokers.{DeviousJoker, Joker}
import score.Score

import scala.collection.mutable.ArrayBuffer

class ThreeOfAKindTest extends munit.FunSuite {
  var validThreeOfAKind: ArrayBuffer[Card] = _
  var fullHouse: ArrayBuffer[Card] = _
  var twoPair: ArrayBuffer[Card] = _

  var deviousJoker: Joker = _
  
  var combination: PokerCombination = _
  
  var emptyScore: Score = _
  
  override def beforeEach(context: BeforeEach): Unit = {
    validThreeOfAKind = ArrayBuffer(
      new Card(new Queen, new Heart),
      new Card(new Queen, new Diamond),
      new Card(new Queen, new Spade),
      new Card(new Five, new Club),
      new Card(new Seven, new Heart)
    )

    fullHouse = ArrayBuffer(
      new Card(new King, new Heart),
      new Card(new King, new Diamond),
      new Card(new King, new Spade),
      new Card(new Five, new Club),
      new Card(new Five, new Heart)
    )

    twoPair = ArrayBuffer(
      new Card(new Ten, new Heart),
      new Card(new Ten, new Diamond),
      new Card(new Five, new Club),
      new Card(new Five, new Heart),
      new Card(new Ace, new Spade)
    )

    deviousJoker = new DeviousJoker
    
    combination = new ThreeOfAKind
    
    emptyScore = new Score(0,0)
  }

  test("isCombination - should detect three cards of same rank") {
    assert(combination.isCombination(validThreeOfAKind))
  }

  test("isCombination - should allow full house") {
    assert(combination.isCombination(fullHouse))
  }

  test("isCombination - should reject other hands") {
    assert(!combination.isCombination(twoPair))
  }

  test("applyEffect - should return as unmodified Score when combination doesn't trigger joker's ability") {
    assertEquals(combination.applyEffect(emptyScore, deviousJoker), new Score(0, 0))
  }

  test("getRelevantCards - should return exactly three matching cards") {
    val (relevant, remaining) = combination.getRelevantCards(validThreeOfAKind)
    assertEquals(relevant.size, 3)
    assert(relevant.forall(_.rank == new Queen))
    assertEquals(remaining.size, 2)
  }
}