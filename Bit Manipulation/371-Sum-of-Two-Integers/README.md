# LeetCode 371 – Sum of Two Integers

## Intuition

    The goal is to calculate the sum of two integers without using the `+` and `-` operators.
    
    We can use bit manipulation to perform addition.
    
    - XOR (`^`) calculates the sum without considering carry.
    - AND (`&`) identifies the positions where both bits are 1.
    - Left shift (`<< 1`) moves the carry to the next bit position.

    We repeat this process until there is no carry left.

## Approach

    1. Use a `while` loop that runs until `b` becomes 0.
    2. Calculate the carry using `(a & b) << 1`.
    3. Calculate the sum without carry using `a ^ b`.
    4. Update `b` with the calculated carry.
    5. Repeat until no carry remains.
    6. Return `a` as the final sum.

## Complexity Analysis

    - **Time Complexity:** O(1) – For 32-bit integers, the number of iterations is bounded by the number of bits.
    - **Space Complexity:** O(1) – Only a few extra variables are used.

## Key Concepts

    - Bit Manipulation
    - XOR (`^`)
    - Bitwise AND (`&`)
    - Left Shift (`<<`)
    - Carry Calculation

**Status:** Solved
