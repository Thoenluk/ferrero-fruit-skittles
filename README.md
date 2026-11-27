# ferrero-fruit-skittles

Because someone had to make a sim for Frostfire Mage and like fel am I leaving it to some slopware.

This simulation is a little different than most. Rather than running tens or hundreds of thousands of randomised
encounters and praying the truth is somewhere in the average, it collapses all possibilities into a single average. For
example, if you cast a Frostfire Bolt with a 60% chance to crit, normal simulations would roll a random chance if it
crits. **This one** applies 60% of a crit's damage and 40% of a non-crit, including the corresponding Ignite and
giving you 0.6 charges of Heating Up.

This is of course impossible in actual reality, but if you think about it: Out of 10 fights, there are 6 where it crit,
and 4 where it didn't. It works out the same mathematically, just with a lot less computation. Likewise, Ignite is dealt
instantly as it "rolls" and never loses damage even if it is refreshed. Frostfire Bolt's dot damage is accurately
clipped when refreshed, however.

This is one of those repositories that are provided mostly for CV purposes and in the hope it may be useful to you. UX
(or, any UI at all, for that matter) has been intentionally neglected as that would cost time in which I could be
playing WoW Forever.

## Q&A

* Why?
  ** Because nobody else had done it and I trust my own research over LLM slop.
* Why only integers?
  ** Because you can abstract to 0.1% or 0.1s steps pretty well, and this avoids rounding inaccuracies.
  ** Well, beyond those caused by the intentional flooring division, you know.
* Why squash averages?
  ** Because this runs in half a millisecond and your precious 100'000 iteration sim doesn't, you know.
  ** All sims are wrong. Some due to intentional limitations, others because they're slop or the author has no idea what
  they are doing.
  ** This sim does not represent a dps number you will hit in reality. At best you may average to its prediction.
  ** But the sim output IS _representative_, which is what matters. A higher sim output should correspond to higher dps
  in reality.
* Why so few features?
  ** That's what I cared to implement for now. I'll probably rejigger it to test talent builds and use numbers above
  level 40. You know, when I level up. 