package jokers

import deck.cards.ranks.{Ace, Eight, Five, Four, Jack, King, Nine, Queen, Seven, Six, Ten, Three, Two}
import deck.cards.suits.{Club, Diamond, Heart, Spade}
import munit.FunSuite
import pokercombinations.combinations.{Flush, FourOfAKind, FullHouse, HighCard, Pair, Straight, StraightFlush, ThreeOfAKind, TwoPair}
import score.Score

class JokerTest extends FunSuite {
  var deviousJoker: Joker = _
  var evenSteven: Joker = _
  var nullJoker: Joker = _
  var emptyScore: Score = _

  var ace: Ace = _
  var two: Two = _
  var three: Three = _
  var four: Four = _
  var five: Five = _
  var six: Six = _
  var seven: Seven = _
  var eight: Eight = _
  var nine: Nine = _
  var ten: Ten = _
  var jack: Jack = _
  var queen: Queen = _
  var king: King = _

  var club: Club = _
  var diamond: Diamond = _
  var heart: Heart = _
  var spade: Spade = _

  var highCard: HighCard = _
  var pair: Pair = _
  var twoPair: TwoPair = _
  var threeOfAKind: ThreeOfAKind = _
  var straight: Straight = _
  var flush: Flush = _
  var fullHouse: FullHouse = _
  var fourOfAKind: FourOfAKind = _
  var straightFlush: StraightFlush = _

  override def beforeEach(context: BeforeEach): Unit = {
    deviousJoker = new DeviousJoker
    evenSteven = new EvenSteven
    nullJoker = null
    emptyScore = new Score(0,0)

    ace = new Ace
    two = new Two
    three = new Three
    four = new Four
    five = new Five
    six = new Six
    seven = new Seven
    eight = new Eight
    nine = new Nine
    ten = new Ten
    jack = new Jack
    queen = new Queen
    king = new King

    club = new Club
    diamond = new Diamond
    heart = new Heart
    spade = new Spade

    highCard = new HighCard
    pair = new Pair
    twoPair = new TwoPair
    threeOfAKind = new ThreeOfAKind
    straight = new Straight
    flush = new Flush
    fullHouse = new FullHouse
    fourOfAKind = new FourOfAKind
    straightFlush = new StraightFlush
  }
  
  test("equals - jokers with same description should be equal") {
    assertEquals(deviousJoker, new DeviousJoker)
  }

  test("equals - jokers with different descriptions should be unequal") {
    assertNotEquals(deviousJoker, evenSteven)
  }

  test("equals - should return false when comparing with null") {
    assertNotEquals(deviousJoker, nullJoker)
  }
  
  test("equals - instance should equal itself") {
    assertEquals(deviousJoker, deviousJoker)
  }

  test("toString - should return name and description") {
    assertEquals(deviousJoker.toString,
      "Devious Joker: +100 Chips if played hand contains a Straight")
  }
  
  test("description - should return the correct description as String") {
    assertEquals(deviousJoker.description,
      "+100 Chips if played hand contains a Straight")
  }

  test("applyEffectToRank - should return unmodified score for Ace") {
    assertEquals(deviousJoker.applyEffectToRank(ace, emptyScore), emptyScore)
  }

  test("applyEffectToRank - should return unmodified score for Two") {
    assertEquals(deviousJoker.applyEffectToRank(two, emptyScore), emptyScore)
  }

  test("applyEffectToRank - should return unmodified score for Three") {
    assertEquals(deviousJoker.applyEffectToRank(three, emptyScore), emptyScore)
  }

  test("applyEffectToRank - should return unmodified score for Four") {
    assertEquals(deviousJoker.applyEffectToRank(four, emptyScore), emptyScore)
  }

  test("applyEffectToRank - should return unmodified score for Five") {
    assertEquals(deviousJoker.applyEffectToRank(five, emptyScore), emptyScore)
  }

  test("applyEffectToRank - should return unmodified score for Six") {
    assertEquals(deviousJoker.applyEffectToRank(six, emptyScore), emptyScore)
  }

  test("applyEffectToRank - should return unmodified score for Seven") {
    assertEquals(deviousJoker.applyEffectToRank(seven, emptyScore), emptyScore)
  }

  test("applyEffectToRank - should return unmodified score for Eight") {
    assertEquals(deviousJoker.applyEffectToRank(eight, emptyScore), emptyScore)
  }

  test("applyEffectToRank - should return unmodified score for Nine") {
    assertEquals(deviousJoker.applyEffectToRank(nine, emptyScore), emptyScore)
  }

  test("applyEffectToRank - should return unmodified score for Ten") {
    assertEquals(deviousJoker.applyEffectToRank(ten, emptyScore), emptyScore)
  }

  test("applyEffectToRank - should return unmodified score for Jack") {
    assertEquals(deviousJoker.applyEffectToRank(jack, emptyScore), emptyScore)
  }

  test("applyEffectToRank - should return unmodified score for Queen") {
    assertEquals(deviousJoker.applyEffectToRank(queen, emptyScore), emptyScore)
  }

  test("applyEffectToRank - should return unmodified score for King") {
    assertEquals(deviousJoker.applyEffectToRank(king, emptyScore), emptyScore)
  }

  test("applyEffectToSuit - should return unmodified score for Club") {
    assertEquals(deviousJoker.applyEffectToSuit(club, emptyScore), emptyScore)
  }

  test("applyEffectToSuit - should return unmodified score for Diamond") {
    assertEquals(deviousJoker.applyEffectToSuit(diamond, emptyScore), emptyScore)
  }

  test("applyEffectToSuit - should return unmodified score for Heart") {
    assertEquals(deviousJoker.applyEffectToSuit(heart, emptyScore), emptyScore)
  }

  test("applyEffectToSuit - should return unmodified score for Spade") {
    assertEquals(deviousJoker.applyEffectToSuit(spade, emptyScore), emptyScore)
  }

  test("applyEffectToCombination - should return unmodified score for HighCard") {
    assertEquals(deviousJoker.applyEffectToCombination(highCard, emptyScore), emptyScore)
  }

  test("applyEffectToCombination - should return unmodified score for Pair") {
    assertEquals(deviousJoker.applyEffectToCombination(pair, emptyScore), emptyScore)
  }

  test("applyEffectToCombination - should return unmodified score for TwoPair") {
    assertEquals(deviousJoker.applyEffectToCombination(twoPair, emptyScore), emptyScore)
  }

  test("applyEffectToCombination - should return unmodified score for ThreeOfAKind") {
    assertEquals(deviousJoker.applyEffectToCombination(threeOfAKind, emptyScore), emptyScore)
  }

  test("applyEffectToCombination - should return unmodified score for Straight") {
    assertEquals(evenSteven.applyEffectToCombination(straight, emptyScore), emptyScore)
  }

  test("applyEffectToCombination - should return unmodified score for Flush") {
    assertEquals(deviousJoker.applyEffectToCombination(flush, emptyScore), emptyScore)
  }

  test("applyEffectToCombination - should return unmodified score for FullHouse") {
    assertEquals(deviousJoker.applyEffectToCombination(fullHouse, emptyScore), emptyScore)
  }

  test("applyEffectToCombination - should return unmodified score for FourOfAKind") {
    assertEquals(deviousJoker.applyEffectToCombination(fourOfAKind, emptyScore), emptyScore)
  }

  test("applyEffectToCombination - should return unmodified score for StraightFlush") {
    assertEquals(evenSteven.applyEffectToCombination(straightFlush, emptyScore), emptyScore)
  }
}
