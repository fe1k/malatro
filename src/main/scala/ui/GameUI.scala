package ui

import controller.GameController
import controller.states.*

import scala.collection.mutable.ArrayBuffer
import scala.io.StdIn
import scala.io.StdIn.readLine

class GameUI {
  private val seed: Long = System.currentTimeMillis()
  private val controller = new GameController(seed)

  def start(): Unit = {
    println("\n\uD83C\uDCCFI'm Jumbo, welcome to Malatro!")
    println("Enter any key to start: ")
    val input = StdIn.readLine()
    controller.toDealHandState()

    mainLoop()
  }

  private def mainLoop(): Unit = {
    while (true) {
      controller.state match {
        case _: SelectCardsState => handleSelectCards()
        case _: SelectActionState => handleSelectAction()
        case _: DealHandState => controller.deal()
        case _: PlayCardsState => controller.play()
        case _: DiscardCardsState => controller.discard()
        case _: SelectBlindState => controller.toDealHandState()
        case _: GameOverState =>
          println("\n\uD83C\uDCCF GAME OVER. House always wins.")
          return
        case _ => println("Unhandled state.")
      }
    }
  }

  private def handleSelectCards(): Unit = {
    var success = false

    while (!success) {
      try {
        clearConsole()
        println("\n🎯 Current score: " + controller.accumulatedScore.result + " / " + controller.blindTarget)
        println("♣\uFE0F Your hand:")
        controller.playerCards.zipWithIndex.foreach {
          case (card, i) => println(s"$i: $card")
        }

        println("\n🎭 Jokers in hand:")
        if (controller.playerJokers.isEmpty) println("None")
        else controller.playerJokers.foreach(j => println(s"- $j"))

        println(
          s"""
             |🔢 Enter the indexes of the cards you want to select (comma-separated).
             |Or type one of the following commands:
             | - 'r' to sort by rank (high to low)
             | - 's' to sort by suit
             |""".stripMargin)

        val input = StdIn.readLine().trim.toLowerCase

        input match {
          case "r" =>
            controller.playerHand.sortByRank()
          case "s" =>
            controller.playerHand.sortBySuit()
          case _ =>
            val indexes = input.split(",").map(_.trim.toInt).to(ArrayBuffer)

            if (!indexes.forall(i => i >= 0 && i < controller.playerCards.length)) {
              throw new IndexOutOfBoundsException("One or more indexes are out of range.")
            }

            controller.selectedIndexes = indexes
            controller.toSelectActionState()
            success = true
        }
      } catch {
        case _: NumberFormatException =>
          println("⚠️ Invalid input. Please enter numbers separated by commas.")
        case _: IndexOutOfBoundsException =>
          println("⚠️ Some indexes are out of range. Try again.")
        case e: Exception =>
          println(s"⚠️ Unexpected error: ${e.getMessage}")
      }
    }
  }

  private def handleSelectAction(): Unit = {
    println("Choose an action:")
    println("1 - Play selected cards")
    println("2 - Discard selected cards")
    val input = readLine()

    input match {
      case "1" => controller.toPlayCardsState()
      case "2" => controller.toDiscardCardsState()
      case _ =>
        println("Invalid option. Try again.")
        handleSelectAction()
    }
  }

  private def clearConsole(): Unit = {
    println("\u001b[H\u001b[2J")
  }
}
