package hand.exceptions

class MaxCardsExceededException
  extends HandException("A hand cannot have more than 8 cards.")
