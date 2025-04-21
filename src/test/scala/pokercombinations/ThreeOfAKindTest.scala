package pokercombinations

import cards.Card
import cards.ranks.{Ace, King, Queen, Jack, Ten, Seven, Five}
import cards.suits.{Heart, Diamond, Spade, Club}
import scala.collection.mutable.ArrayBuffer
import munit.FunSuite

class ThreeOfAKindTest extends munit.FunSuite {
  var validThreeOfAKind: ArrayBuffer[Card] = _
  var fullHouse: ArrayBuffer[Card] = _
  var twoPair: ArrayBuffer[Card] = _

  override def beforeEach(context: BeforeEach): Unit = {
    validThreeOfAKind = ArrayBuffer(
      new Card(Queen, Heart),
      new Card(Queen, Diamond),
      new Card(Queen, Spade),
      new Card(Five, Club),
      new Card(Seven, Heart)
    )

    fullHouse = ArrayBuffer(
      new Card(King, Heart),
      new Card(King, Diamond),
      new Card(King, Spade),
      new Card(Five, Club),
      new Card(Five, Heart)
    )

    twoPair = ArrayBuffer(
      new Card(Ten, Heart),
      new Card(Ten, Diamond),
      new Card(Five, Club),
      new Card(Five, Heart),
      new Card(Ace, Spade)
    )
  }

  test("isCombination - should detect three cards of same rank") {
    val combination = new ThreeOfAKind
    assert(combination.isCombination(validThreeOfAKind))
  }

  test("isCombination - should reject full house") {
    val combination = new ThreeOfAKind
    assert(!combination.isCombination(fullHouse))
  }

  test("isCombination - should reject two pair") {
    val combination = new ThreeOfAKind
    assert(!combination.isCombination(twoPair))
  }
}