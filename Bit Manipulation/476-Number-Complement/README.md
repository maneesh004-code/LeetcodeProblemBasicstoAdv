# LeetCode 476 – Number Complement

## Intuition

    The complement of a number is obtained by flipping all its bits within its binary representation.
    
    We can use bit manipulation to solve this problem.
    
    First, create a mask containing all `1`s with the same number of bits as the original number. Then use the XOR (`^`) operator with the original number to flip all its bits.

## Approach

    1. Store the original number in a temporary variable `temp`.
    2. Initialize `mask = 0`.
    3. Use a `while` loop until `temp` becomes 0.
    4. Left shift the mask by one position and add `1` using `(mask << 1) | 1`.
    5. Right shift `temp` by one position to process the next bit.
    6. After creating the mask, XOR it with the original number.
    7. Return the result.

## Complexity Analysis
    
    - **Time Complexity:** O(log n) – We traverse the binary digits of the number to create the mask.
    - **Space Complexity:** O(1) – Only a few extra variables are used.

## Key Concepts

    - Bit Manipulation
    - Bitwise XOR (`^`)
    - Left Shift (`<<`)
    - Right Shift (`>>`)
    - Bit Masking

**Status:** Solved
