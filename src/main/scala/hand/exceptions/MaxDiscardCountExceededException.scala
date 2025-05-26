package hand.exceptions

class MaxDiscardCountExceededException
  extends HandException("You cannot discard more than 3 times per hand.")
