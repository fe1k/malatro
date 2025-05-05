package cards.ranks

/** Represents the Ace rank with dual order support.
 * 
 * @note `order=1` by default, but has `secondaryOrder=14` for high straights.
 */
object Ace extends Rank{
  val value: Int = 11
  val order: Int = 1
  val kind: String = "Uneven"

  /**
   * Secondary order for high straights (10-J-Q-K-A)
   */
  val secondaryOrder: Int = 14
}
