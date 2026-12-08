# LeetCode 190 – Reverse Bits

## Intuition

    The goal is to reverse all 32 bits of a given integer.
    
    We extract the last bit of the given number using the bitwise AND (`&`) operator and add it to the answer. We repeat this process 32 times to build the reversed bit sequence.

## Approach

    1. Initialize `ans = 0` to store the reversed bits.
    2. Run a loop exactly 32 times because an integer contains 32 bits.
    3. Left shift `ans` by 1 position to make space for the next bit.
    4. Extract the last bit of `n` using `n & 1`.
    5. Add the extracted bit to `ans` using the bitwise OR (`|`) operator.
    6. Right shift `n` using the unsigned right shift operator (`>>>`).
    7. Return `ans`.

## Complexity Analysis

    - **Time Complexity:** O(1) – The loop always runs exactly 32 times.
    - **Space Complexity:** O(1) – Only one extra variable is used.

## Key Concepts
    
    - Bit Manipulation
    - Bitwise AND (`&`)
    - Bitwise OR (`|`)
    - Left Shift (`<<`)
    - Unsigned Right Shift (`>>>`)

**Status:** Solved
