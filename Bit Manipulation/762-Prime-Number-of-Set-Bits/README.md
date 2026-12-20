# LeetCode 762 – Prime Number of Set Bits in Binary Representation

## Intuition
    A set bit is a bit whose value is `1` in binary representation.
    
    For every number between `left` and `right`, we count the number of set bits. If this count is a prime number, we increase our answer.
    
    For example:
    
    `n = 10`
    
    Binary representation: `1010`
    
    Number of set bits = `2`
    
    Since 2 is a prime number, this number is counted.

## Approach
    1. Initialize `ans = 0` to store the final count.
    2. Run a loop from `left` to `right`.
    3. For every number:
       - Initialize `count = 0`.
       - Use `num & 1` to check the last bit.
       - If the last bit is `1`, increase the count.
       - Right-shift the number to check the next bit.
    4. Check whether the total set-bit count is prime:
       - If `count <= 1`, it is not prime.
       - Otherwise, check whether any number from `2` to `count - 1` divides it.
    5. If the count is prime, increase `ans`.
    6. Return `ans`.

## Complexity Analysis
    - **Time Complexity:** O((right - left + 1) × (log right + √log right)) – We count set bits and check whether each count is prime.
    - **Space Complexity:** O(1) – Only a few variables are used.

## Key Concepts
    - Binary Representation
    - Set Bits
    - Bitwise AND (`&`)
    - Right Shift (`>>`)
    - Prime Number Checking

**Status:** Solved
