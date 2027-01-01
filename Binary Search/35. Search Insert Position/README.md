# LeetCode 35 – Search Insert Position

## Intuition
    We are given a sorted array and a target value.
    
    We need to find the index of the target. If the target is not present, we need to return the index where it should be inserted to maintain the sorted order.
    
    We can solve this problem using **Binary Search** because the array is already sorted.

## Approach
    1. Initialize two pointers:
       - `start = 0`
       - `end = nums.length - 1`
    2. Run a `while` loop while `start <= end`.
    3. Calculate the middle index using `(start + end) / 2`.
    4. Compare `nums[mid]` with the target:
       - If both are equal, return `mid`.
       - If the target is greater, search in the right half by updating `start = mid + 1`.
       - Otherwise, search in the left half by updating `end = mid - 1`.
    5. If the target is not found, return `start`.

  **Why return `start`?**

    When the loop ends, `start` points to the correct position where the target can be inserted while maintaining sorted order.
    
    ## Example Dry Run
    
    **Input:** `nums = [1, 3, 5, 6]`, `target = 2`
    
    | start | end | mid | nums[mid] | Action |
    |---:|---:|---:|---:|---|
    | 0 | 3 | 1 | 3 | Search left |
    | 0 | 0 | 0 | 1 | Search right |
    | 1 | 0 | - | - | Loop ends |
    
    Now `start = 1`, so the target should be inserted at index 1.
    
    **Output:** `1`

## Complexity Analysis
    - **Time Complexity:** O(log n) – Binary Search reduces the search space by half in every iteration.
    - **Space Complexity:** O(1) – Only a few variables are used.

## Key Concepts
    - Binary Search
    - Sorted Array
    - Two Pointers (`start` and `end`)
    - Middle Index
    - Insertion Position

**Status:** Solved
