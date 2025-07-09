package ui

import controller.GameController

import java.awt.{BorderLayout, Dimension}
import javax.swing.*
import javax.swing.WindowConstants.EXIT_ON_CLOSE

object MalatroApp extends JFrame("🃏 Malatro") {
  private val seed: Long = System.currentTimeMillis()
  private val controller = new GameController(seed)

  def main(args: Array[String]): Unit = {
    setDefaultCloseOperation(EXIT_ON_CLOSE)
    setPreferredSize(new Dimension(800, 600))
    setLayout(new BorderLayout())

    val titleLabel = new JLabel("🃏 I'm Jumbo, welcome to Malatro!", SwingConstants.CENTER)
    titleLabel.setFont(titleLabel.getFont.deriveFont(24f))

    val startButton = new JButton("Start Game")
    startButton.addActionListener(_ => {
      remove(titleLabel)
      remove(startButton)
      revalidate()
      repaint()
      startGame()
    })

    add(titleLabel, BorderLayout.CENTER)
    add(startButton, BorderLayout.SOUTH)

    pack()
    setLocationRelativeTo(null)
    setVisible(true)
  }

  def startGame(): Unit = {
    val label = new JLabel("🎮 Game has started!", SwingConstants.CENTER)
    label.setFont(label.getFont.deriveFont(20f))
    add(label, BorderLayout.CENTER)
    revalidate()
    repaint()
  }
}

