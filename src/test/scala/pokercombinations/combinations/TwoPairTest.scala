package pokercombinations.combinations

import deck.cards.Card
import deck.cards.ranks.{Ace, Eight, Five, King, Queen, Seven, Six}
import deck.cards.suits.{Club, Diamond, Heart, Spade}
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

  test("getRelevantCards - should return only the two pairs as relevant cards") {
    // Setup a hand with exactly two pairs (Aces and Kings) and one extra card
    val handWithTwoPairs = ArrayBuffer(
      new Card(new Ace, new Heart), // First pair
      new Card(new Ace, new Diamond), // First pair
      new Card(new King, new Spade), // Second pair
      new Card(new King, new Club), // Second pair
      new Card(new Queen, new Heart) // Extra card
    )

    val (relevantCards, extraCards) = combination.getRelevantCards(handWithTwoPairs)

    // Verify we got exactly 4 relevant cards (2 pairs)
    assertEquals(relevantCards.size, 4)

    // Verify both pairs are included
    assertEquals(relevantCards.count(_.rank == new Ace), 2)
    assertEquals(relevantCards.count(_.rank == new King), 2)

    // Verify the extra card is correctly identified
    assertEquals(extraCards.size, 1)
    assertEquals(extraCards.head.rank, new Queen)
    assertEquals(extraCards.head.suit, new Heart)
  }
}