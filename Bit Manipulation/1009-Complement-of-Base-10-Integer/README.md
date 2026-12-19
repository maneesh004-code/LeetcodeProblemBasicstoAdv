# LeetCode 1009 – Complement of Base 10 Integer

## Intuition
    The complement of a number is obtained by flipping all its bits (0 becomes 1 and 1 becomes 0).
    
    We only need to flip the bits up to the most significant set bit, not all 32 bits.
    
    For example:
    
    `n = 5`
    
    Binary: `101`
    
    Complement: `010`
    
    Answer: `2`

## Approach
    1. Handle the special case: if `n == 0`, return `1`.
    2. Create a temporary variable `temp = n` and initialize `mask = 0`.
    3. Use a while loop until `temp` becomes 0.
    4. In every iteration:
       - Left-shift `mask` by 1.
       - Add 1 using bitwise OR (`|`).
       - Right-shift `temp` by 1.
    5. After the loop, `mask` contains all 1s with the same number of bits as `n`.
    6. Use XOR (`^`) between `n` and `mask` to flip the required bits.

## Complexity Analysis
    - **Time Complexity:** O(log n) – We process each bit of the number.
    - **Space Complexity:** O(1) – Only a few variables are used.

## Key Concepts
    - Bitwise XOR (`^`)
    - Bitwise OR (`|`)
    - Left Shift (`<<`)
    - Right Shift (`>>`)
    - Bit Masking

**Status:** Solved
