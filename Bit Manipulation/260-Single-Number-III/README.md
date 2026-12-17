# LeetCode 260 – Single Number III

## Intuition

    In this problem, every number appears exactly twice except for two numbers that appear only once.
    
    We can use the XOR (`^`) operator and bit manipulation to find those two unique numbers.
    
    When we XOR all array elements, duplicate numbers cancel each other, leaving the XOR of the two unique numbers.
    
    Next, we find the rightmost set bit using `xor & (-xor)`. This bit helps us divide the array into two groups.
    
    The two unique numbers will belong to different groups because their bits differ at this position.

## Approach
    
    1. Initialize `xor = 0`.
    2. Traverse the array and XOR all elements. Duplicate numbers cancel each other, leaving the XOR of the two unique numbers.
    3. Find the rightmost set bit using `xor & (-xor)`.
    4. Initialize two variables `a = 0` and `b = 0`.
    5. Traverse the array again and divide the numbers into two groups:
       - If `(nums[i] & bit) == 0`, XOR the number with `a`.
       - Otherwise, XOR the number with `b`.
    6. Duplicate numbers cancel within their respective groups.
    7. Return the two unique numbers in an array.

## Complexity Analysis

    - **Time Complexity:** O(n) – We traverse the array twice.
    - **Space Complexity:** O(1) – Only a few extra variables are used. The returned array stores the required output.

## Key Concepts

    - Bit Manipulation
    - XOR (`^`)
    - Rightmost Set Bit
    - Two's Complement
    - Bitwise AND (`&`)
    - Array Traversal

**Status:** Solved
