package pokercombinations.checkers

import cards.Card
import cards.ranks.{Ace, Two, Three, Four}
import cards.suits.{Heart, Diamond, Club}
import scala.collection.mutable.ArrayBuffer
import munit.FunSuite

class GroupCheckerTest extends munit.FunSuite {
  var threeOfAKindHand: ArrayBuffer[Card] = _
  var twoPairHand: ArrayBuffer[Card] = _
  var singleCardsHand: ArrayBuffer[Card] = _

  override def beforeEach(context: BeforeEach): Unit = {
    threeOfAKindHand = ArrayBuffer(
      new Card(Ace, Heart),
      new Card(Ace, Diamond),
      new Card(Ace, Club),
      new Card(Two, Heart),
      new Card(Three, Heart)
    )

    twoPairHand = ArrayBuffer(
      new Card(Two, Heart),
      new Card(Two, Diamond),
      new Card(Three, Heart),
      new Card(Three, Diamond),
      new Card(Four, Heart)
    )
  }

  test("countRanks - should return correct counts") {
    val result = GroupChecker.countRanks(threeOfAKindHand)
    assertEquals(result(Ace), 3)
    assertEquals(result(Two), 1)
    assertEquals(result(Three), 1)
  }

  test("hasGroupOfSize - should return true for existing group of given size") {
    assert(GroupChecker.hasGroupOfSize(threeOfAKindHand, 3))
  }

  test("hasMultipleGroups should return true for two pairs") {
    assert(GroupChecker.hasMultipleGroups(twoPairHand, 2))
  }
}
