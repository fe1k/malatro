package hand.exceptions

class TooFewCardsDiscardedException
  extends HandException("You must discard at least 1 card.")
