
# LeetCode 338 – Counting Bits

## Intuition
  We need to count the number of 1s (set bits) in the binary representation of every number from `0` to `n`.
  Instead of counting the set bits of each number separately, we can use the results of previously calculated numbers.
  We use the formula:
  `ans[i] = ans[i / 2] + (i % 2)`
  Here, `i / 2` removes the last binary bit, and `i % 2` tells us whether the last bit is 1 or 0.
  This helps us calculate the answer for each number using previously stored results.

## Approach

1. Create an integer array `ans` of size `n + 1`.
2. Initialize `ans[0] = 0` because binary representation of 0 contains no set bits.
3. Run a for loop from `i = 1` to `n`.
4. Calculate the number of set bits using `ans[i / 2] + (i % 2)`.
5. Store the result in `ans[i]`.
6. Repeat until all numbers from 1 to n are processed.
7. Finally, return the `ans` array.

## Complexity Analysis

- **Time Complexity:** O(n) – We iterate from 1 to n only once.
- **Space Complexity:** O(n) – We use an extra array of size `n + 1` to store the results.

## Key Concepts

- Dynamic Programming
- Binary Representation
- Bit Manipulation
- Array
- Reusing Previously Calculated Results

**Status:** Solved
