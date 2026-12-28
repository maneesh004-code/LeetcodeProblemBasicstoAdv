# LeetCode 326 – Power of Three

## Intuition
    A number is a power of three if it can be written as \(3^k\), where `k` is a non-negative integer.
    
    For example:
    - 3 = 3¹ → Power of Three
    - 9 = 3² → Power of Three
    - 27 = 3³ → Power of Three
    - 12 → Not a Power of Three
    
    We can repeatedly divide the number by 3. If the final result becomes 1, the number is a power of three.

## Approach
    1. First, check whether `n` is less than or equal to 0. If yes, return `false`.
    2. Run a `while` loop as long as `n % 3 == 0`.
    3. Divide `n` by 3 in every iteration.
    4. Continue until `n` is no longer divisible by 3.
    5. Finally, check whether `n == 1`.
    6. If it is 1, return `true`; otherwise, return `false`.

## Example Dry Run

    **Input:** `n = 27`
    
    | Iteration | n | Operation |
    |---|---:|---|
    | 1 | 27 | 27 / 3 = 9 |
    | 2 | 9 | 9 / 3 = 3 |
    | 3 | 3 | 3 / 3 = 1 |
    | End | 1 | Return true |
    
    **Output:** `true`

## Complexity Analysis
    - **Time Complexity:** O(log₃ n) – We divide the number by 3 in every iteration.
    - **Space Complexity:** O(1) – Only the input variable is updated; no extra data structure is used.

## Key Concepts
    - Power of Three
    - While Loop
    - Modulus Operator (`%`)
    - Integer Division (`/`)
    - Conditional Statements

**Status:** Solved
