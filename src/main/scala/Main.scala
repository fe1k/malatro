import model.greet

object Main {
  def main(args: Array[String]): Unit = {
    println("Please enter your name: ")
    val name = scala.io.StdIn.readLine()
    greet(name)
  }
}
