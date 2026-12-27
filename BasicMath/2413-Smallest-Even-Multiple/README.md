# LeetCode 2413 – Smallest Even Multiple

## Intuition
    We need to find the smallest positive number that is divisible by both `n` and `2`.
    
    If `n` is already even, it is the smallest even multiple.
    
    If `n` is odd, multiplying it by 2 gives the smallest even multiple.

## Approach
    1. Check whether `n` is divisible by 2 using `n % 2 == 0`.
    2. If the condition is true, return `n`.
    3. Otherwise, return `n * 2`.

## Example Dry Run

    **Example 1:**
    
    Input: `n = 5`
    
    - 5 % 2 = 1
    - Since 5 is odd, return 5 × 2.
    
    Output: `10`
    
    **Example 2:**
    
    Input: `n = 6`
    
    - 6 % 2 = 0
    - Since 6 is already even, return 6.
    
Output: `6`

## Complexity Analysis
    - **Time Complexity:** O(1) – Only one condition is checked.
    - **Space Complexity:** O(1) – No extra space is used.

## Key Concepts
    - Even and Odd Numbers
    - Modulus Operator (`%`)
    - Conditional Statements
    - Multiples

**Status:** Solved
