package controller.states
/
import controller.GameController

import scala.util.Random

class SelectBlindState(context: GameController) extends AbstractGameState(context) {
  
  override def toDealHandState(): Unit = {
    // Arbitrary target score, may change
    val minTarget: Int = 1120
    val maxTarget: Int = 3360
    
    val targetScore: Int = Random.between(minTarget, maxTarget)
    
    context.blindTarget = targetScore
    
    context.setState(new DealHandState(context))
  }
}

