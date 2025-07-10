package controller.observer

/** Represents an entity that can be observed by one or more Observers. */
trait Subject {

  /** Registers an Observer so that it will receive update notifications.
   *
   * @param observer the Observer to register
   */
  def registerObserver(observer: Observer): Unit

  /** Notifies all registered Observers by invoking their `update` method. */
  def notifyObserver(): Unit
}
