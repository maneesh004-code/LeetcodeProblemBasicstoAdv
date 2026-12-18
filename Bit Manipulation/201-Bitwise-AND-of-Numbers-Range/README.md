# LeetCode 201 – Bitwise AND of Numbers Range

## Intuition
    We need to find the bitwise AND of all numbers between `left` and `right`.
    
    Instead of calculating AND for every number, we can find the common binary prefix of `left` and `right`. The remaining bits will become zero.

## Approach
    1. Initialize `count = 0` to count the number of right shifts.
    2. Run a loop until `left` and `right` become equal.
    3. Right-shift both numbers by one position in each iteration.
    4. Increase `count` after every shift.
    5. When both numbers become equal, left-shift the result by `count` positions to restore the common prefix.

## Complexity Analysis
    - **Time Complexity:** O(log n) – We shift the numbers until they become equal.
    - **Space Complexity:** O(1) – Only one extra variable is used.

## Key Concepts
    - Bitwise AND (`&`)
    - Right Shift (`>>`)
    - Left Shift (`<<`)
    - Common Binary Prefix

**Status:** Solved
