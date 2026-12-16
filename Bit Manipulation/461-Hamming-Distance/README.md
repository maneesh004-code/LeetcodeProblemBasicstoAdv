# LeetCode 461 – Hamming Distance

## Intuition

    The Hamming Distance between two integers is the number of positions where their binary bits are different.
    
    We can use the XOR (`^`) operator to find the different bit positions.
    
    XOR gives `1` when two bits are different and `0` when they are the same.
    
    After performing XOR on both numbers, we count the number of set bits (`1`s) in the result.

## Approach

    1. Calculate `x ^ y` and store the result in `ans`.
    2. Initialize `count = 0`.
    3. Run a `while` loop until `ans` becomes 0.
    4. Check the last bit using `(ans & 1)`.
    5. If the last bit is `1`, increment `count`.
    6. Right shift `ans` by one position using `>>`.
    7. Repeat until all bits are checked.
    8. Return `count`.

## Complexity Analysis

    - **Time Complexity:** O(log(max(x, y))) – We traverse the binary bits of the XOR result.
    - **Space Complexity:** O(1) – Only two extra variables are used.

## Key Concepts

    - Bit Manipulation
    - Bitwise XOR (`^`)
    - Bitwise AND (`&`)
    - Right Shift (`>>`)
    - Hamming Distance
    - Counting Set Bits

**Status:** Solved
