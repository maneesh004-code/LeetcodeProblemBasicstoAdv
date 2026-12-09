# LeetCode 268 – Missing Number

## Intuition

    The array contains numbers from `0` to `n`, but one number is missing.
    
    We can use the XOR (`^`) operator to find the missing number.
    
    The XOR of two same numbers is always `0`, and XOR with `0` gives the same number.
    
    By XORing all array elements and all numbers from `0` to `n`, duplicate numbers cancel each other, leaving only the missing number.

## Approach

    1. Initialize `ans` with `nums.length` because the numbers range from `0` to `n`.
    2. Traverse the array using a `for` loop.
    3. XOR the current index and array element with `ans`.
    4. Duplicate numbers cancel each other because `a ^ a = 0`.
    5. Return `ans`, which contains the missing number.

## Complexity Analysis

    - **Time Complexity:** O(n) – We traverse the array only once.
    - **Space Complexity:** O(1) – No extra data structure is used.

## Key Concepts

    - Bit Manipulation
    - XOR (`^`)
    - Array Traversal
    - Duplicate Cancellation

**Status:** Solved
