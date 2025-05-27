package jokers

import cards.Card
import score.Score

import scala.collection.mutable.ArrayBuffer

/** A specific Joker that grants bonus chips based on face cards.
 *
 * `ScaryFace` is a concrete implementation of `AbstractJoker` whose ability is:
 * "Played face cards give +30 Chips when scored".
 * Currently, this effect is not implemented and the method returns a neutral score.
 *
 * @constructor Creates a `ScaryFace` joker with a predefined description.
 */
class ScaryFace
  extends AbstractJoker("Played face cards give +30 Chips when scored") {

  override def applyEffectToType(kind: String, score: Score): Score = {
    if (kind == "Face") {
      Score(score.chips + 30, score.mult)
    } else{
      score
    }
  }
}