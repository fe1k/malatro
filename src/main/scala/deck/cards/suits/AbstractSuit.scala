package deck.cards.suits

abstract class AbstractSuit  (private val _name: String) extends Suit {
  def name: String = _name

  override def equals(obj: Any): Boolean = {
    if (obj.isInstanceOf[Suit]){
      val that = obj.asInstanceOf[Suit]
      this.name == that.name
    }else{
      false
    }
  }

  override def hashCode(): Int = _name.hashCode()

  override def toString: String = symbol
  
  def symbol: String
}