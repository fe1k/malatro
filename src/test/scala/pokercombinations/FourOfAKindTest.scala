package pokercombinations

import cards.Card
import cards.ranks.{Ace, King, Queen, Seven, Five}
import cards.suits.{Heart, Diamond, Spade, Club}
import scala.collection.mutable.ArrayBuffer
import munit.FunSuite

class FourOfAKindTest extends munit.FunSuite {
  var validFourOfAKind: ArrayBuffer[Card] = _
  var invalidFourOfAKind: ArrayBuffer[Card] = _

  override def beforeEach(context: BeforeEach): Unit = {
    validFourOfAKind = ArrayBuffer(
      new Card(Ace, Heart),
      new Card(Ace, Diamond),
      new Card(Ace, Spade),
      new Card(Ace, Club),
      new Card(King, Heart)
    )
    
    invalidFourOfAKind = ArrayBuffer(
      new Card(Queen, Heart),
      new Card(Queen, Diamond),
      new Card(Queen, Spade),
      new Card(Five, Club),
      new Card(Seven, Heart)
    )
  }

  test("isCombination - should detect four cards of same rank") {
    val combination = new FourOfAKind
    assert(combination.isCombination(validFourOfAKind))
  }

  test("isCombination - should reject other combinations") {
    val combination = new FourOfAKind
    assert(!combination.isCombination(invalidFourOfAKind))
  }
  
}