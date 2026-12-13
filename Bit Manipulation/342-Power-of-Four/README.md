# LeetCode 342 – Power of Four

## Intuition

    A power of four is a number that can be expressed as `4^x`.
    
    A power of four must satisfy two conditions:
    
    1. It must be positive and contain exactly one set bit (`1`) in its binary representation.
    2. The set bit must be at an even position, starting from position 0.

    We can use bit manipulation to check both conditions efficiently.

## Approach

    1. If `n <= 0`, return `false` because powers of four are always positive.
    2. Check `(n & (n - 1)) != 0`. If true, the number contains more than one set bit, so return `false`.
    3. Use the mask `0x55555555` to check whether the set bit is at an even position.
    4. If `(n & 0x55555555) != 0`, return `true`.
    5. Otherwise, return `false`.

## Complexity Analysis

    - **Time Complexity:** O(1) – Only a fixed number of bitwise operations are performed.
    - **Space Complexity:** O(1) – No extra data structure is used.

## Key Concepts

    - Bit Manipulation
    - Bitwise AND (`&`)
    - Power of Two
    - Binary Representation
    - Bit Masking (`0x55555555`)

**Status:** Solved
