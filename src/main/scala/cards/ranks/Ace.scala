package cards.ranks

/** Represents the Ace rank with dual order support.
 ** @note `order=1` by default, but has `secondaryOrder=14` for high straights.
 */
object Ace extends AbstractRank(
  _value = 11,
  _order = 1,
  _kind = "Uneven"
) {
  private val _secondaryOrder: Int = 14
  def secondaryOrder: Int = _secondaryOrder
}