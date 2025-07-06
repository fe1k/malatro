package deck.cards

import deck.cards.ranks.*
import deck.cards.suits.*
import deck.cards.Card
import deck.cards.ranks.{Ace, King, Queen, Two}
import deck.cards.suits.{Club, Diamond, Heart, Spade}
import jokers.{EvenSteven, GreedyJoker, Joker}
import score.Score

import scala.collection.mutable.ArrayBuffer

class CardTest extends munit.FunSuite {
  var aceOfClubs: Card = _
  var aceOfSpades: Card = _
  var twoOfClubs: Card = _
  var twoOfSpades: Card = _
  var twoOfDiamonds: Card = _
  var kingOfHearts: Card = _
  var queenOfDiamonds: Card = _
  var nullCard: Card = _

  var evenSteven: Joker = _
  var greedyJoker: Joker = _
  var emptyJokerList: ArrayBuffer[Joker] = _
  var evenStevenJokerList: ArrayBuffer[Joker] = _
  var greedyJokerList: ArrayBuffer[Joker] = _
  var twoJokerList: ArrayBuffer[Joker] = _

  var emptyScore: Score = _

  override def beforeEach(context: BeforeEach): Unit = {
    aceOfClubs = new Card(new Ace, new Club)
    aceOfSpades = new Card(new Ace, new Spade)
    twoOfClubs = new Card(new Two, new Club)
    twoOfSpades = new Card(new Two, new Spade)
    twoOfDiamonds = new Card(new Two, new Diamond)
    kingOfHearts = new Card(new King, new Heart)
    queenOfDiamonds = new Card(new Queen, new Diamond)
    nullCard = null

    evenSteven = new EvenSteven
    greedyJoker = new GreedyJoker
    emptyJokerList = ArrayBuffer[Joker]()
    evenStevenJokerList = ArrayBuffer[Joker](evenSteven)
    greedyJokerList = ArrayBuffer[Joker](greedyJoker)
    twoJokerList = ArrayBuffer[Joker](evenSteven, greedyJoker)

    emptyScore = new Score(0, 0)
  }

  test("equals - identical cards should be equal") {
    assertEquals(aceOfClubs, new Card(new Ace, new Club))
  }

  test("equals - different suits should make cards unequal") {
    assertNotEquals(aceOfClubs, aceOfSpades)
  }

  test("equals - different ranks should make cards unequal") {
    assertNotEquals(aceOfClubs, twoOfClubs)
  }

  test("equals - completely different cards should be unequal") {
    assertNotEquals(aceOfClubs, twoOfSpades)
  }

  test("equals - should return false when comparing with null") {
    assertNotEquals(aceOfClubs, nullCard)
  }

  test("equals - card should equal itself") {
    assertEquals(aceOfClubs, aceOfClubs)
  }

  test("rank - should return the correct rank as Rank type") {
    assertEquals(aceOfClubs.rank, new Ace)
    assertEquals(kingOfHearts.rank, new King)
  }

  test("suit - should return the correct suit as Suit type") {
    assertEquals(aceOfClubs.suit, new Club)
    assertEquals(queenOfDiamonds.suit, new Diamond)
  }
  
  test("rank= - should set a new Rank correctly") {
    aceOfClubs.rank = new Two
    assertEquals(aceOfClubs.rank, new Two)
  }
  
  test("suit= - should set a new Rank correctly") {
    aceOfClubs.suit = new Diamond
    assertEquals(aceOfClubs.suit, new Diamond)
  }

  test("applyScore - should return same score with rank value added to chips when given an empty joker list") {
    assertEquals(aceOfClubs.applyScore(emptyScore, emptyJokerList), new Score(11, 0))
  }

  test("applyScore - should apply rank joker effect after adding rank value to chips") {
    // 1. First, it adds rank value to chips: (0,0) -> (2,0)
    // 2. Then, it applies EvenSteven's effect: (2,0) -> (2,4)
    assertEquals(twoOfClubs.applyScore(emptyScore, evenStevenJokerList), new Score(2, 4))
  }

  test("applyScore - should apply suit joker effect after adding rank value to chips") {
    // 1. First, it adds rank value to chips: (0,0) -> (10,0)
    // 2. Then, it applies GreedyJoker's effect: (10,0) -> (10,3)
    assertEquals(queenOfDiamonds.applyScore(emptyScore, greedyJokerList), new Score(10, 3))
  }

  test("applyScore - should apply multiple jokers sequentially") {
    // 1. First, it adds rank value to chips: (0,0) -> (2,0)
    // 2. Then, it applies suits effects (GreedyJoker): (2,0) -> (2,3)
    // 3. Finally, it applies ranks effects (EvenSteven): (2,3) -> (2,7)
    assertEquals(twoOfDiamonds.applyScore(emptyScore, twoJokerList), new Score(2, 7))
  }
}