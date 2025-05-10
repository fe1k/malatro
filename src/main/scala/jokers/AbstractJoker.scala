  package jokers

  import cards.Card
  import score.Score

  import scala.collection.mutable.ArrayBuffer

  /** Abstract base class for implementing jokers
   *
   * @constructor Creates a new Joker with the given description
   * @param _description Description of joker's ability
   */
  abstract class AbstractJoker(protected val _description: String) extends Joker {

    /** Getter for description */
    def description: String = _description

    /** Checks if two jokers are equal (same description) */
    override def equals(obj: Any): Boolean = {
      if (obj.isInstanceOf[Joker]) {
        val that = obj.asInstanceOf[Joker]
        this.description == that.description
      }else{
        false
      }
    }

    def applyEffect(playedCards: ArrayBuffer[Card], score: Score): Score
  }
