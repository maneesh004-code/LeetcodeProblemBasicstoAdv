# LeetCode 367 – Valid Perfect Square

## Intuition
    A perfect square is a number that can be obtained by multiplying an integer by itself.
    
    For example:
    - 16 = 4 × 4 → Perfect Square
    - 25 = 5 × 5 → Perfect Square
    - 20 → Not a Perfect Square
    
    We need to check whether the given number is a perfect square without using the built-in square root function.

## Approach
    1. Start a loop from `i = 1`.
    2. Continue the loop while `i <= num / i`.
    3. Check whether `i * i == num`.
    4. If the condition is true, return `true`.
    5. If no value satisfies the condition, return `false`.
    
    **Why use `i <= num / i`?**
    
    Instead of checking `i * i <= num`, we use division to avoid integer overflow for large numbers.

## Example Dry Run

    **Input:** `num = 16`
    
    | i | i × i | Condition |
    |---|---|---|
    | 1 | 1 | Not equal to 16 |
    | 2 | 4 | Not equal to 16 |
    | 3 | 9 | Not equal to 16 |
    | 4 | 16 | Equal to 16 |
    
    **Output:** `true`

## Complexity Analysis
    - **Time Complexity:** O(√num) – The loop runs up to the square root of the given number.
    - **Space Complexity:** O(1) – Only one loop variable is used.

## Key Concepts
    - Loops
    - Perfect Square
    - Multiplication
    - Division Operator (`/`)
    - Integer Overflow

**Status:** Solved
