package cards.ranks

/** Base trait for card ranks (Ace, King, Two, etc.).
 *
 * Any implementation of this trait must provide a value, an order
 * and a kind to represent the rank of a playing card.
 */
trait Rank {

  /**
   * Numerical value used for scoring
   * (e.g. King.value = 10).
   */
  val value: Int

  /**
   * Order of rank that defines relative position between ranks
   * (e.g. King.order = 13).
   */
  val order: Int

  /**
   * Kind of rank that categorizes it
   * (e.g. King.kind = "Face").
   */
  val kind: String
}
