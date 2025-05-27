package cards.suits

import jokers.Joker
import score.Score

abstract class AbstractSuit  (private val _name: String) extends Suit {
  
  def name:String = _name
  
  def applyEffect(score: Score, j: Joker): Score = j.applyEffectToSuit(this, score)
}