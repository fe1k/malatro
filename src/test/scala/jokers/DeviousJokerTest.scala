package jokers

import cards.Card
import cards.ranks.{Ace, Two}
import cards.suits.{Diamond, Spade}
import hand.Hand
import score.Score

import scala.collection.mutable.ArrayBuffer

class DeviousJokerTest extends munit.FunSuite {
  var deviousJoker: Joker = _
  var AceS: Card = _
  var TwoD: Card = _
  var validCardList: ArrayBuffer[Card] = _
  var invalidCardList: ArrayBuffer[Card] = _
  var jokerList: ArrayBuffer[Joker] = _
  var validHand: Hand = _
  var invalidHand: Hand = _
  var result: Score = _

  override def beforeEach(context: BeforeEach): Unit = {
    deviousJoker = new DeviousJoker
    AceS = new Card(Ace, Spade)
    TwoD = new Card(Two, Diamond)
    validCardList = ArrayBuffer[Card](AceS, AceS, TwoD, TwoD)
    invalidCardList = ArrayBuffer[Card](AceS)
    jokerList = ArrayBuffer[Joker](deviousJoker)
    validHand = new Hand(validCardList, jokerList)
    invalidHand = Hand(invalidCardList, jokerList)
    result = Score(0,0)
  }

  test("shouldApplyEffect - a hand with 2 diamonds should return (true, 2)"){
    assertEquals(deviousJoker.shouldApplyEffect(validHand),
      (true, 2))
  }

  test("shouldApplyEffect - a hand without diamonds should return false"){
    assertEquals(deviousJoker.shouldApplyEffect(invalidHand), (false, 0))
  }
  
  test("applyEffect - after applying the effect to a valid hand," +
    " the score should be correct"){
    assertEquals(deviousJoker.applyEffect(Score(0,0)), result)
  }
}
