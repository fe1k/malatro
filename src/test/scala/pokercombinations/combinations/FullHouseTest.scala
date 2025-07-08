package pokercombinations.combinations

import deck.cards.Card
import deck.cards.ranks.{Ace, Five, King, Queen, Seven, Ten}
import deck.cards.suits.{Club, Diamond, Heart, Spade}
import jokers.{DeviousJoker, Joker}
import score.Score

import scala.collection.mutable.ArrayBuffer

class FullHouseTest extends munit.FunSuite {
  var validFullHouse: ArrayBuffer[Card] = _
  var threeOfAKind: ArrayBuffer[Card] = _
  var twoPair: ArrayBuffer[Card] = _
  var fourOfAKind: ArrayBuffer[Card] = _
  var pair: ArrayBuffer[Card] = _
  
  var deviousJoker: Joker = _
  
  var combination: PokerCombination = _
  
  var emptyScore: Score = _

  override def beforeEach(context: BeforeEach): Unit = {
    validFullHouse = ArrayBuffer(
      new Card(new King, new Heart),
      new Card(new King, new Diamond),
      new Card(new King, new Spade),
      new Card(new Five, new Club),
      new Card(new Five, new Heart)
    )

    threeOfAKind = ArrayBuffer(
      new Card(new Queen, new Heart),
      new Card(new Queen, new Diamond),
      new Card(new Queen, new Spade),
      new Card(new Seven, new Club),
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
    
    combination = new FullHouse
    
    emptyScore = new Score(0,0)
  }

  test("isCombination - should detect a full house") {
    assert(combination.isCombination(validFullHouse))
  }

  test("isCombination - should reject three of a kind without pair") {
    assert(!combination.isCombination(threeOfAKind))
  }

  test("isCombination - should reject other hands") {
    assert(!combination.isCombination(twoPair))
  }

  test("applyEffect - should return as unmodified Score when combination doesn't trigger joker's ability") {
    assertEquals(combination.applyEffect(emptyScore, deviousJoker), new Score(0, 0))
  }

  test("getRelevantCards - should return all cards as relevant and none as extra") {
    val (relevant, extra) = combination.getRelevantCards(validFullHouse)

    assertEquals(relevant, validFullHouse)
    assertEquals(extra.size, 0)
  }
}