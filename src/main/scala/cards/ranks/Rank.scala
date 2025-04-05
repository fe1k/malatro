package cards.ranks

/** Base trait for card ranks (Ace, King, Two, etc.).
 *
 * @param value Numerical value used for scoring (e.g. Ace = 11).
 * @param order Sorting position in the deck (e.g. King = 12).
 * @param kind Category of rank (e.g. "Face").
 */
trait Rank {
  val value: Int
  val order: Int
  val kind: String
}
