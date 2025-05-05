package pokercombinations.combinations

/** Abstract base class for poker hand combinations with common equality implementation.
 *
 * Provides default implementations for combination name handling and equality comparison.
 * All concrete poker combinations should extend this class to maintain consistent
 * equality behavior based on combination names.
 *
 * Two combinations are considered equal if they have the same name, regardless of
 * other attributes like scoring values.
 *
 * @example Checking combination equality:
 * {{{
 * val flush1 = new Flush
 * val flush2 = new Flush
 * flush1 == flush2  // true (same combination name)
 * }}}
 */
abstract class AbstractPokerCombination extends PokerCombination {
  val name: String

  /** Getter for name */
  def getName: String = name

  /** Checks if two combinations are equal (same name) */
  override def equals(obj: Any): Boolean = {
    if (obj.isInstanceOf[PokerCombination]) {
      val p = obj.asInstanceOf[PokerCombination]
      name == p.getName
    }else{
      false
    }
  }
}
