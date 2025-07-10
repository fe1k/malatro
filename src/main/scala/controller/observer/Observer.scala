package controller.observer

/** Represents an entity that can be notified of changes in a Subject. */
trait Observer {
  /** Called by the Subject to inform this Observer that something has changed. */
  def update(): Unit
}
