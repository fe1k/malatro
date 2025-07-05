package controller.states

import controller.GameController
import score.ScoreCalculator

class PlayCardsState(context: GameController) extends AbstractGameState(context) {

  override def drawCards(): Unit = {
    val indexesToPlay = context.selectedIndexes
    
    val playedCards = context.playerHand.playCards(indexesToPlay)
    
    val score = ScoreCalculator.calculateScore(playedCards, context.playerHand.jokers)
    
    context.accumulatedScore = context.accumulatedScore.addChips(score.chips).addMult(score.mult)
    
    if (context.accumulatedScore.result >= context.blindTarget) {
      // Rest some context values before setting new state
      context.setState(new SelectBlindState(context))
    } else if (context.playerHand.playCount >= context.playerHand.maxPlays) {
      context.setState(new GameOverState(context))
    } else {
      context.setState(new DealHandState(context))
    }
  }
}
