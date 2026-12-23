# LeetCode 69 – Sqrt(x)

## Intuition
    We need to find the square root of a non-negative integer `x` and return only its integer part.
    
    We can use **Binary Search** to find the largest integer whose square is less than or equal to `x`.
    
    For example:
    
    `x = 8`
    
    - \(2 \times 2 = 4\)
    - \(3 \times 3 = 9\)
    
    Since 9 is greater than 8, the answer is **2**.

## Approach
    1. First, handle the special cases:
       - If `x == 0` or `x == 1`, return `x`.
    2. Initialize:
       - `start = 1`
       - `end = x / 2`
       - `ans = 0`
    3. Run Binary Search while `start <= end`.
    4. Calculate the middle value:
       - `mid = start + (end - start) / 2`
    5. Check whether `mid` is a valid square root:
       - If `mid <= x / mid`, store `mid` in `ans` and search on the right side.
       - Otherwise, search on the left side.
    6. Continue until the search is complete.
    7. Return `ans`.
    
    **Why use `mid <= x / mid` instead of `mid * mid <= x`?**
    
    Using division avoids integer overflow that can happen when multiplying large numbers.
    
## Example Dry Run
    
    **Input:** `x = 8`
    
    | start | end | mid | Condition | Action |
    |---:|---:|---:|---|---|
    | 1 | 4 | 2 | 2 <= 8/2 | ans = 2, search right |
    | 3 | 4 | 3 | 3 > 8/3 | Search left |
    | 3 | 2 | - | Loop ends | Return 2 |

**Output:** `2`

## Complexity Analysis
    - **Time Complexity:** O(log x) – Binary Search reduces the search space by half in every iteration.
    - **Space Complexity:** O(1) – Only a few variables are used.

## Key Concepts
    - Binary Search
    - Integer Square Root
    - Division Operator (`/`)
    - Avoiding Integer Overflow
    - Search Space Reduction

**Status:** Solved
