# LeetCode 4 – Median of Two Sorted Arrays

## Intuition
    We are given two sorted arrays, and we need to find their median without merging them.
    
    We can use **Binary Search** on the smaller array to divide both arrays into two parts.
    
    Our goal is to make sure:
    - All elements on the left side are smaller than or equal to all elements on the right side.
    - Both sides contain almost the same number of elements.
    
    Once we find the correct partition, we can calculate the median.

## Approach
    1. First, check which array is smaller. If `nums1` is larger, swap the arrays using recursion.
    2. Initialize `low = 0` and `high = m`, where `m` is the size of the smaller array.
    3. Apply Binary Search on the smaller array.
    4. Calculate the partition positions:
       - `mid1` divides the first array.
       - `mid2` divides the second array.
    5. Find the four boundary values:
       - `left1` and `right1` from the first array.
       - `left2` and `right2` from the second array.
    6. Check whether the partition is correct:
       - `left1 <= right2`
       - `left2 <= right1`
    7. If the partition is correct:
       - For an even total number of elements, return the average of the two middle values.
       - For an odd total number of elements, return the maximum value from the left side.
    8. If `left1 > right2`, move the binary search to the left.
    9. Otherwise, move the binary search to the right.
    10. Return `0.0` if no valid partition is found.

## Example Dry Run

    **Input:**
    
    `nums1 = [1, 3]`
    
    `nums2 = [2]`
    
    Since the first array is larger, we swap the arrays.
    
    Now:
    
    `nums1 = [2]`
    
    `nums2 = [1, 3]`

Correct partition:

    | Array | Left Part | Right Part |
    |---|---|---|
    | nums1 | 2 | ∞ |
    | nums2 | 1 | 3 |
    
    - Maximum of left side = 2
    - Minimum of right side = 3
    - Total elements = 3 (odd)
    
    Therefore:

    **Output:** `2.0`

## Complexity Analysis
    - **Time Complexity:** O(log(min(m, n))) – Binary Search is performed on the smaller array.
    - **Space Complexity:** O(1) – Only a few variables are used.

## Key Concepts
    - Binary Search
    - Sorted Arrays
    - Array Partitioning
    - Two Arrays
    - Median Calculation
    - Integer.MIN_VALUE and Integer.MAX_VALUE

**Status:** Solved
