  package jokers

  import deck.cards.ranks.{Ace, Eight, Five, Four, Jack, King, Nine, Queen, Rank, Seven, Six, Ten, Three, Two}
  import deck.cards.suits.{Club, Diamond, Heart, Spade}
  import pokercombinations.combinations.{Flush, FourOfAKind, FullHouse, HighCard, Pair, PokerCombination, Straight, StraightFlush, ThreeOfAKind, TwoPair}
  import score.Score

  /** Abstract base class for implementing jokers
   *
   * @constructor Creates a new Joker with the given description
   * @param _description Description of joker's ability
   */
  abstract class AbstractJoker(protected val _description: String, protected val _name: String) extends Joker {
    
    def description: String = _description
    
    def name: String = _name

    /** Checks if two jokers are equal (same description) */
    override def equals(obj: Any): Boolean = {
      if (obj.isInstanceOf[Joker]) {
        val that = obj.asInstanceOf[Joker]
        this.description == that.description
      }else{
        false
      }
    }

    override def toString: String = s"$_name: $_description"

    def applyEffectToSuit(club: Club, score: Score): Score = score
    def applyEffectToSuit(diamond: Diamond, score: Score): Score = score
    def applyEffectToSuit(heart: Heart, score: Score): Score = score
    def applyEffectToSuit(spade: Spade, score: Score): Score = score

    def applyEffectToRank(ace: Ace, score: Score): Score = score
    def applyEffectToRank(two: Two, score: Score): Score = score
    def applyEffectToRank(three: Three, score: Score): Score = score
    def applyEffectToRank(four: Four, score: Score): Score = score
    def applyEffectToRank(five: Five, score: Score): Score = score
    def applyEffectToRank(six: Six, score: Score): Score = score
    def applyEffectToRank(seven: Seven, score: Score): Score = score
    def applyEffectToRank(eight: Eight, score: Score): Score = score
    def applyEffectToRank(nine: Nine, score: Score): Score = score
    def applyEffectToRank(ten: Ten, score: Score): Score = score
    def applyEffectToRank(jack: Jack, score: Score): Score = score
    def applyEffectToRank(queen: Queen, score: Score): Score = score
    def applyEffectToRank(king: King, score: Score): Score = score

    def applyEffectToCombination(highCard: HighCard, score: Score): Score = score
    def applyEffectToCombination(pair: Pair, score: Score): Score = score
    def applyEffectToCombination(twoPair: TwoPair, score: Score): Score = score
    def applyEffectToCombination(threeOfAKind: ThreeOfAKind, score: Score): Score = score
    def applyEffectToCombination(straight: Straight, score: Score): Score = score
    def applyEffectToCombination(flush: Flush, score: Score): Score = score
    def applyEffectToCombination(fullHouse: FullHouse, score: Score): Score = score
    def applyEffectToCombination(fourOfAKind: FourOfAKind, score: Score): Score = score
    def applyEffectToCombination(straightFlush: StraightFlush, score: Score): Score = score
  }
