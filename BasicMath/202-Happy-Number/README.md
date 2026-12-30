# LeetCode 202 – Happy Number

## Intuition
    A happy number is a number that eventually becomes `1` when we repeatedly replace the number with the sum of the squares of its digits.
    
    For example:
    
    `n = 19`
    
    - 1² + 9² = 82
    - 8² + 2² = 68
    - 6² + 8² = 100
    - 1² + 0² + 0² = 1
    
    Since the final result is 1, **19 is a Happy Number**.
    
    If a number gets repeated, it means a cycle exists and the number will never reach 1.

## Approach
    1. Create a `HashSet` to store previously visited numbers.
    2. Run a `while` loop until `n` becomes 1.
    3. Check whether the current number is already present in the HashSet:
       - If yes, return `false` because a cycle exists.
    4. Add the current number to the HashSet.
    5. Initialize `sum = 0`.
    6. Extract each digit using `n % 10`.
    7. Calculate the square of the digit and add it to `sum`.
    8. Remove the last digit using `n / 10`.
    9. Assign `sum` back to `n` and repeat the process.
    10. If `n` becomes 1, return `true`.

## Example Dry Run

    **Input:** `n = 19`
    
    | Step | Calculation | New Number |
    |---|---|---:|
    | 1 | 1² + 9² | 82 |
    | 2 | 8² + 2² | 68 |
    | 3 | 6² + 8² | 100 |
    | 4 | 1² + 0² + 0² | 1 |
    
    **Output:** `true`

## Complexity Analysis
    - **Time Complexity:** O(log n) per digit-square calculation, with the HashSet preventing repeated cycles. The number of distinct values visited is bounded for this process.
    - **Space Complexity:** O(1) – The HashSet stores a bounded number of possible values for this process.

## Key Concepts
    - HashSet
    - Cycle Detection
    - Digit Extraction
    - Sum of Squares
    - Modulus Operator (`%`)
    - Integer Division (`/`)

**Status:** Solved
