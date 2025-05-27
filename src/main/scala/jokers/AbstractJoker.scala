  package jokers

  import cards.Card
  import cards.ranks.Rank
  import cards.suits.Suit
  import pokercombinations.combinations.PokerCombination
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

    def applyEffectToSuit(suit: Suit, score: Score): Score = score
    
    def applyEffectToType(kind: String, score: Score): Score = score
    
    def applyEffectToCombination(combination: PokerCombination, score: Score): Score = score
  }
