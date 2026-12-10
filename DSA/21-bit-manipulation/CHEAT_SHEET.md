# Bit cheat sheet

| Objective | Identity / rule | Domain |
|---|---|---|
| set/clear/toggle/check | OR / AND~ / XOR / nonzeroANDmask | index0..31helpers |
| clear lowest1 | x&(x−1) |32bitwordwrap |
| positive power2 | x>0andclear-lowest==0 | signedpositiveint |
| pair cancellation | x^x=0 | exactmultiplicitypromise |
| carry addition | xorplus(left-shiftAND) | wraporcheckedpolicy |
| quotient | descending shifted magnitudes | widenMINbeforeabs |
| submasks | (sub−1)&mask;stop0 | budgetexponentialoutput |
| Gray | b^(b>>>1) | width/orderexplicit |
| maximumXOR | highestbitprefixfeasibility | unsignedobjective |
| rangeAND | commonhighprefix | unsigned32longbounds |

Do not equate intandlongshift masks, signedandunsignedorder, or checkedandwrappedresults. FullJava source/manualexamples are generated without new tests. [Lessons](README.md) · [Exercises](EXERCISES.md)
