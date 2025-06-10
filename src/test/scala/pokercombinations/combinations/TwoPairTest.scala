package pokercombinations.combinations

import cards.Card
import cards.ranks.*
import cards.suits.{Club, Diamond, Heart, Spade}
import jokers.{DeviousJoker, Joker}
import score.Score

import scala.collection.mutable.ArrayBuffer

class TwoPairTest extends munit.FunSuite {
  var validTwoPair: ArrayBuffer[Card] = _
  var singlePair: ArrayBuffer[Card] = _
  var fullHouse: ArrayBuffer[Card] = _

  var deviousJoker: Joker = _

  var combination: PokerCombination = _

  var emptyScore: Score = _

  override def beforeEach(context: BeforeEach): Unit = {
    validTwoPair = ArrayBuffer(
      new Card(new Ace, new Heart),
      new Card(new Ace, new Diamond),
      new Card(new King, new Spade),
      new Card(new King, new Club),
      new Card(new Queen, new Heart)
    )

    singlePair = ArrayBuffer(
      new Card(new Eight, new Heart),
      new Card(new Eight, new Diamond),
      new Card(new Seven, new Spade),
      new Card(new Six, new Club),
      new Card(new Five, new Heart)
    )

    fullHouse = ArrayBuffer(
      new Card(new Queen, new Heart),
      new Card(new Queen, new Diamond),
      new Card(new Queen, new Spade),
      new Card(new Seven, new Club),
      new Card(new Seven, new Heart)
    )

    deviousJoker = new DeviousJoker

    combination = new TwoPair

    emptyScore = new Score(0,0)
  }

  test("isCombination - should detect two distinct pairs") {
    assert(combination.isCombination(validTwoPair))
  }

  test("isCombination - should reject single pair") {
    assert(!combination.isCombination(singlePair))
  }

  test("isCombination - should reject other hands") {
    assert(!combination.isCombination(fullHouse))
  }

  test("applyEffect - should return an unmodified Score when combination doesn't trigger joker's ability") {
    assertEquals(combination.applyEffect(emptyScore, deviousJoker), new Score(0,0))
  }
}