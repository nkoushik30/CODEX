# Bit worked answers

## 1. Word model

−8word ends11111000. Signed>>1replicates the high1and yields−4; unsigned>>>1introduces0and yields2147483644. Bit31mask isMINbut is a valid bit pattern. Java raw intcount32is masked to0; chapter helpers instead reject it. AND/OR/XOR/NOT operate independently on all32positions; signed numerical order is a different interpretation.

## 2. Counts

12clears1100→1000→0,count2. −1has32ones; MINhas one set bit but is not a positive signed power of two. Count[i]=Count[i>>>1]+(i&1)produces0/1/1/2/1/2for0..5. Positivity excludes0and negative one-bit words from the power test.

## 3. Occurrences

Pairs cancel byx^x=0and associativity. Mod3bitstates cycle00→01→10→00; each bit is independent, including sign. Two singles3/5xor110and isolated010separates them while identical pairs stay together. Missing-range XOR cancels present0/1/3against0/1/2/3and leaves2. Invalid multiplicities are not generally diagnosed by an XOR result; they are stated preconditions.

## 4. Masks

For two indexed items:00[],01[first],10[second],11[both]. Submask101sequence5/4/1/0uses(sub−1)&maskand stops afterzero. Across all masks each item has3statuses(outside,inmaskonly,insubmask),giving3^n. BitmaskDPneeds extra boundary information such aslastvertex; one word of representation still admits exponentially many states.

## 5. Arithmetic

5+3wordpairs evolve(101,011)→(110,010)→(100,100)→(000,1000)→(1000,000),sum8. XORignorescarry,ANDshiftmovescarryleft. MAX+1wrapsMINor throws under the checked API. For−7/3, positive magnitude7subtracts6, quotient2/remainder1, then sign gives−2. Widen beforeabsMIN. MIN/−1produces magnitude2^31: checkedthrows, practiceclampsMAX, rawJavawouldwrapMIN; these are distinct declared policies.

## 6. Max XOR

5xor25=28. A candidate prefixc exists iff somep hasp^c in the prefix set; greedy keeps the most significant feasible1because it dominates all lower bits. The certificate pair can change during refinement. Fullword0xor−1is unsigned4294967295, so store/report in long. Trie operations support dynamic/range extensions; a rebuilt prefix set is a value-only alternative.

## 7. Gray

For2bits, binary0/1/2/3map toGray0/1/3/2. Adjacent/wrap XORs1/2/1/2each have one bit. g_i=b_i xor b_(i+1),so prefixXORtelescopes tobinary; Gray11xor01=10recoversrank2. Unsigned shifts make every32bitinverse terminate. Width0is one0word, with no claim of a one-bit self-transition.

## 8. Tricks

XOR0..ncyclesn/1/n+1/0by nmod4; interval XOR cancels two prefixes. AND5..7shifts101/111to10/11then1/1and restores00for100=4. Reverse all32positions even after remaining input becomes0; reverse1isMINword. x&−xisolates a low1and x&(x−1)clears it under fixed-width wrap, includingMIN. Longholds unsigned32values and a32-step range-prefix restoration safely.
