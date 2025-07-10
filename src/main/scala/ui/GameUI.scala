package ui

import controller.GameController
import controller.states.*
import hand.exceptions.{InvalidCardIndexException, InvalidIndexesException}

import scala.collection.mutable.ArrayBuffer
import scala.io.StdIn
import scala.io.StdIn.readLine

class GameUI {
  private val seed: Long = System.currentTimeMillis()
  private val controller = new GameController(seed)

  private val blindWinLines: ArrayBuffer[String] = ArrayBuffer(
    "You Aced it!",
    "You dealt with that pretty well!",
    "Looks like you weren't bluffing!",
    "Too bad these chips are all virtual...",
    "How the turn tables",
    "Looks like I've taught you well!",
    "You made some heads up plays!",
    "Good thing I didn't bet against you!"
  )

  private val gameOverLines: ArrayBuffer[String] = ArrayBuffer(
    "Maybe Go Fish is more our speed...",
    "We folded like a cheap suit!",
    "Time for us to shuffle off and try again!",
    "You know what they say, the house always wins!",
    "Looks like we found out who the real Joker is!",
    "Oh no, were you bluffing too?",
    "Looks like the joke's on us!",
    "If I had hands I would have covered my eyes!",
    "I'm literally a fool, what's your excuse?",
    "What a flop!"
  )

  def start(): Unit = {
    printTitleScreen()
    println("\nPress Enter to start...")
    StdIn.readLine()
    controller.toDealHandState()
    mainLoop()
  }

  private def printTitleScreen(): Unit = {
    println(
      """
        | ███╗   ███╗ █████╗ ██╗      █████╗ ████████╗██████╗  ██████╗
        | ████╗ ████║██╔══██╗██║     ██╔══██╗╚══██╔══╝██╔══██╗██╔═══██╗
        | ██╔████╔██║███████║██║     ███████║   ██║   ██████╔╝██║   ██║
        | ██║╚██╔╝██║██╔══██║██║     ██╔══██║   ██║   ██╔══██╗██║   ██║
        | ██║ ╚═╝ ██║██║  ██║███████╗██║  ██║   ██║   ██║  ██║╚██████╔╝
        | ╚═╝     ╚═╝╚═╝  ╚═╝╚══════╝╚═╝  ╚═╝   ╚═╝   ╚═╝  ╚═╝ ╚═════╝
        |""".stripMargin)

    println("\uD83C\uDCCF Jumbo: Hello there! My name is Jumbo, I'm here to make you LOSE!")
    println("\uD83C\uDCCF Jumbo: Beat as many Blinds as you can.")
  }

  private def mainLoop(): Unit = {
    while (true) {
      controller.state match {
        case _: SelectCardsState => handleSelectCards()
        case _: SelectActionState => handleSelectAction()
        case _: DealHandState =>
          println("Dealing...")
          Thread.sleep(800)
          controller.deal()
        case _: PlayCardsState =>
          println("\nPlaying selected cards...")
          Thread.sleep(800)
          controller.play()
        case _: DiscardCardsState =>
          println("\nDiscarding cards...")
          Thread.sleep(800)
          controller.discard()
        case _: SelectBlindState =>
          println("\n✅ Blind defeated")
          println(s"🃏 Jumbo: ${jumboLine(blindWinLines)}")
          println("\n Press Enter to continue to the next Blind...")
          StdIn.readLine()
          controller.toDealHandState()
        case _: GameOverState =>
          Thread.sleep(800)
          clearConsole()
          printGameOver()
          return
      }
    }
  }

  private def handleSelectCards(): Unit = {
    var success = false

    while (!success) {
      try {
        clearConsole()

        val handLines = ArrayBuffer[String]()
        handLines += "┌───────┬──────────────┐"
        handLines += "│ Index │ Card         │"
        handLines += "├───────┼──────────────┤"

        controller.playerCards.zipWithIndex.foreach {
          case (card, i) =>
            handLines += f"│ $i%-5d │ ${card.toString}%-12s │"
            handLines += "├───────┼──────────────┤"
        }
        handLines(handLines.length - 1) = "└───────┴──────────────┘"

        val rightLines = ArrayBuffer[String]()
        rightLines += ""
        rightLines += "🎯 Current score: " + controller.accumulatedScore + " / " + controller.blindTarget
        rightLines += ""
        rightLines += "🎭 Active Jokers:"
        controller.playerJokers.foreach(j => rightLines += s"- $j")
        rightLines += ""
        rightLines += ""
        rightLines += ""
        rightLines += ""
        rightLines += s"🔵 Plays remaining   : ${controller.playerHand.maxPlays - controller.playerHand.playCount}"
        rightLines += s"🔴 Discards remaining: ${controller.playerHand.maxDiscards - controller.playerHand.discardCount}"
        rightLines += ""
        rightLines += "🎮 Commands:"
        rightLines += " [0-9] - \uD83D\uDD22  Select one or more cards by index (comma separated)"
        rightLines += " r     - \uD83E\uDDEE Sort by rank (high → low)"
        rightLines += " s     - 🎨 Sort by suit"
        rightLines += " d     - \uD83C\uDFB4  Show deck"


        val leftWidth = handLines.map(_.length).max
        val gap = "   "
        val totalLines = math.max(handLines.length, rightLines.length)

        for (i <- 0 until totalLines) {
          val left = if (i < handLines.length) handLines(i) else " " * leftWidth
          val right = if (i < rightLines.length) rightLines(i) else ""
          println(left + gap + right)
        }

        val input = StdIn.readLine("> ")

        input match {
          case "r" =>
            controller.playerHand.sortByRank()
          case "s" =>
            controller.playerHand.sortBySuit()
          case "d" =>
            println("\n🂠 Remaining deck: ")
            println(controller.deck)
            println("\nPress enter to go back...")
            StdIn.readLine()
          case _ =>
            val indexes = input.split(",").map(_.trim.toInt).to(ArrayBuffer)

            if (!indexes.forall(i => i >= 0 && i < controller.playerCards.length)) {
              throw new InvalidCardIndexException
            }

            if (indexes.size > 5) {
              throw new InvalidIndexesException
            }

            controller.selectedIndexes = indexes
            controller.toSelectActionState()
            success = true
        }
      } catch {
        case _: NumberFormatException =>
          println("⚠️ Invalid input. Please enter numbers separated by commas.")
          println("\n Press Enter to continue...")
          StdIn.readLine()
        case _: IndexOutOfBoundsException =>
          println("⚠️ Some indexes are out of range. Try again.")
          println("\n Press Enter to continue...")
          StdIn.readLine()
        case e: InvalidIndexesException =>
          println("️⚠️ Too many indexes selected. Try again.")
          println("\n Press Enter to continue...")
          StdIn.readLine()
      }
    }
  }

  private def handleSelectAction(): Unit = {
    println("⚔\uFE0F Choose an action:")
    println("1 - Play selected cards")
    println("2 - Discard selected cards")
    println("3 - Select cards again")
    val input = readLine()

    input match {
      case "1" => controller.toPlayCardsState()
      case "2" => controller.toDiscardCardsState()
      case "3" => controller.toSelectCardsState()
      case _ =>
        println("Invalid option. Try again.")
    }
  }

  private def printGameOver(): Unit = {
    val quote = jumboLine(gameOverLines)
    println(
      s"""
         |====================  GAME  OVER: Target wasn't reached  ====================
         |
         |🃏  Jumbo says: $quote
         |
         |Final stats
         |-----------
         | Blinds completed : ${controller.completedBlinds}
         | Highest score    : ${controller.highestScore}
         | Total plays      : ${controller.totalPlays}
         | Total discards   : ${controller.totalDiscards}
         |
         |Thanks for playing Malatro!
         |=============================================================================
         |""".stripMargin)
  }

  private def jumboLine(pool: ArrayBuffer[String]): String =
    pool(controller.seed.nextInt(pool.length))

  private def clearConsole(): Unit = {
    println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n")
  }
}
