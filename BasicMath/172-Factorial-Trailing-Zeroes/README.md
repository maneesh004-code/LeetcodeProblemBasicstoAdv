# LeetCode 172 – Factorial Trailing Zeroes

## Intuition
    We need to count the number of trailing zeroes in `n!` (factorial of n).
    
    A trailing zero is created by multiplying `2 × 5 = 10`.
    
    In a factorial, there are usually more factors of 2 than factors of 5. So, we only need to count how many times the factor 5 appears.
    
    Instead of calculating the complete factorial, we can repeatedly divide `n` by 5.

## Approach
    1. Initialize `count = 0` to store the total number of trailing zeroes.
    2. Run a loop while `n > 0`.
    3. Divide `n` by 5.
    4. Add the updated value of `n` to `count`.
    5. Repeat the process until `n` becomes 0.
    6. Return `count`.

**Why divide by 5 repeatedly?**

    - `n / 5` counts multiples of 5.
    - `n / 25` counts additional factors of 5 from multiples of 25.
    - `n / 125` counts additional factors of 5 from multiples of 125.

    This way, we count all factors of 5 correctly.

## Example Dry Run

    **Input:** `n = 25`
    
    | Iteration | n = n / 5 | count |
    |---|---:|---:|
    | 1 | 5 | 5 |
    | 2 | 1 | 6 |
    | 3 | 0 | 6 |
    
    **Output:** `6`
    
    Explanation: `25!` contains 6 trailing zeroes.

## Complexity Analysis
    - **Time Complexity:** O(log₅ n) – We divide `n` by 5 in every iteration.
    - **Space Complexity:** O(1) – Only two variables are used.

## Key Concepts
    - Factorial
    - Trailing Zeroes
    - Prime Factorization
    - Factors of 5
    - Integer Division (`/`)

**Status:** Solved
