package controller

import controller.observer.{Observer, Subject}

import scala.collection.mutable.ArrayBuffer

class Player extends Subject {
  private val observers: ArrayBuffer[Observer] = ArrayBuffer()

  def registerObserver(observer: Observer): Unit = {
    observers += observer
  }

  def notifyObserver(): Unit = {
    observers.foreach(_.update())
  }
}
