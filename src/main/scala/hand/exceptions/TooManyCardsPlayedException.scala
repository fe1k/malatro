package hand.exceptions

class TooManyCardsPlayedException
  extends HandException("You cannot play more than 5 cards at once.")
