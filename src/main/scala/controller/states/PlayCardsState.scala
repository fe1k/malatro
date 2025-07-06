package controller.states

import controller.GameController
import score.ScoreCalculator

class PlayCardsState(context: GameController) extends AbstractGameState(context) {

  override def drawCards(): Unit = {
    val indexesToPlay = context.selectedIndexes
    
    val playedCards = context.playerHand.playCards(indexesToPlay)
    
    val score = ScoreCalculator.calculateScore(playedCards, context.playerJokers)
    
    context.accumulatedScore = context.accumulatedScore.addChips(score.chips).addMult(score.mult)
    
    if (context.accumulatedScore.result >= context.blindTarget) {
      context.setState(new SelectBlindState(context))
    } else if (context.playerHand.playCount >= context.playerHand.maxPlays) {
      context.setState(new GameOverState(context))
    } else {
      context.setState(new DealHandState(context))
    }
  }
}
