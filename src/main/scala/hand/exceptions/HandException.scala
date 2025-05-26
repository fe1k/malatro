package hand.exceptions

class HandException(message: String) extends Exception(message)

class MaxCardsExceededException
  extends HandException("A hand cannot have more than 8 cards.")

class MaxJokersExceededException
  extends HandException("A hand cannot have more than 2 jokers.")

class InvalidCardIndexException
  extends HandException("The specified card index is invalid.")

class InvalidJokerIndexException
  extends HandException("The specified joker index is invalid.")

class MaxPlayCountExceededException
  extends HandException("You cannot play more than 3 times per hand.")

class MaxDiscardCountExceededException
  extends HandException("You cannot discard more than 3 times per hand.")

class TooManyCardsPlayedException
  extends HandException("You cannot play more than 5 cards at once.")

class TooFewCardsPlayedException
  extends HandException("You must play at least 1 card.")

class TooManyCardsDiscardedException
  extends HandException("You cannot discard more than 5 cards at once.")

class TooFewCardsDiscardedException
  extends HandException("You must discard at least 1 card.")

class InvalidIndexesException
  extends HandException("The list of indexes contains at least one out-of-range value.")
