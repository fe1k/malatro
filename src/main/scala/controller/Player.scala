package controller

import controller.observer.{Observer, Subject}
import deck.cards.Card
import hand.Hand
import jokers.Joker

import scala.collection.mutable.ArrayBuffer

class Player extends Subject {
  private val observers: ArrayBuffer[Observer] = ArrayBuffer()

  private var _hand: Hand = new Hand(ArrayBuffer[Card](), ArrayBuffer[Joker]())
  private var _selectedIndexes: ArrayBuffer[Int] = ArrayBuffer[Int]()

  def registerObserver(observer: Observer): Unit = {
    observers += observer
  }

  def notifyObserver(): Unit = {
    observers.foreach(_.update())
  }

  def hand: Hand = _hand
  def selectedIndexes: ArrayBuffer[Int] = _selectedIndexes.clone()
  
  def hand_=(newHand: Hand): Unit = _hand = newHand
  def selectedIndexes_=(newIndexes: ArrayBuffer[Int]): Unit = _selectedIndexes = newIndexes
}
