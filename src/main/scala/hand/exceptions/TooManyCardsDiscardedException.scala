package hand.exceptions

class TooManyCardsDiscardedException
  extends HandException("You cannot discard more than 5 cards at once.")
