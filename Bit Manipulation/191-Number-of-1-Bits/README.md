# LeetCode 191 – Number of 1 Bits

## Intuition

We need to count the number of 1s (set bits) in the binary representation of a given integer.

We can use the bitwise AND operator (`&`) to check the last bit of the number. If the last bit is 1, we increase the count.

Then, we use the unsigned right shift operator (`>>>`) to move to the next bit and repeat the process until the number becomes 0.

## Approach

1. Initialize a variable `count = 0`.
2. Run a while loop until `n` becomes 0.
3. Use `(n & 1)` to check whether the last bit is 1 or 0.
4. If the result is 1, increment the count.
5. Use `n = n >>> 1` to shift the bits one position to the right.
6. Repeat until all bits are checked.
7. Finally, return `count`.

## Complexity Analysis

- **Time Complexity:** O(1) – At most 32 bits are checked because Java integers have a fixed size of 32 bits.
- **Space Complexity:** O(1) – Only one extra variable (`count`) is used.


## Key Concepts

- Bitwise AND (`&`)
- Unsigned Right Shift (`>>>`)
- Binary Representation
- Hamming Weight

**Status:** Solved
