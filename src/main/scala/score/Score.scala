package score

class Score(val chips: Int, val mult: Int) {
  override def equals(obj: Any): Boolean = {
    if (obj.isInstanceOf[Score]){
      val s = obj.asInstanceOf[Score]
      chips == s.chips && mult == s.mult
    }else{
      false
    }
  }
  
  def getChips: Int = chips
  
  def getMult: Int = mult
}
