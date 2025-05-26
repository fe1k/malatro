package hand.exceptions

class MaxJokersExceededException
  extends HandException("A hand cannot have more than 2 jokers.")
