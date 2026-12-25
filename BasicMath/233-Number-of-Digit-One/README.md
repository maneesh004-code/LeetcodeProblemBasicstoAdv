# LeetCode 233 – Number of Digit One

## Intuition
    We need to count how many times the digit `1` appears in all numbers from `1` to `n`.
    
    Instead of checking every number one by one, we can calculate the number of occurrences of `1` at each digit position (ones, tens, hundreds, etc.).

For example:

    **Input:** `n = 13`
    
    Numbers containing digit `1`:
    
    `1, 10, 11, 12, 13`
    
    The digit `1` appears:
    - Once in `1`
    - Once in `10`
    - Twice in `11`
    - Once in `12`
    - Once in `13`

    **Output:** `6`

## Approach
    1. Initialize `count = 0` to store the total occurrences of digit `1`.
    2. Start with `i = 1`, representing the ones position.
    3. Use a loop to process each digit position by multiplying `i` by 10.
    4. Calculate three values:
       - `high = n / (i * 10)` – digits before the current position.
       - `curr = (n / i) % 10` – digit at the current position.
       - `low = n % i` – digits after the current position.
    5. Check the value of `curr`:
       - If `curr == 0`, add `high * i` to the count.
       - If `curr == 1`, add `high * i + low + 1`.
       - If `curr > 1`, add `(high + 1) * i`.
    6. Repeat for every digit position.
    7. Return the total count.

## Example Dry Run

    **Input:** `n = 13`
    
    | Position (i) | high | curr | low | Added count |
    |---:|---:|---:|---:|---:|
    | 1 (ones) | 1 | 3 | 0 | (1 + 1) × 1 = 2 |
    | 10 (tens) | 0 | 1 | 3 | 0 × 10 + 3 + 1 = 4 |
    
    Total count = 2 + 4 = **6**
    
    **Output:** `6`

## Complexity Analysis
    - **Time Complexity:** O(log n) – We process each digit position of the number.
    - **Space Complexity:** O(1) – Only a few variables are used.

## Key Concepts
    - Digit Manipulation
    - Place Value (Ones, Tens, Hundreds)
    - Mathematical Counting
    - Integer Division (`/`)
    - Modulus Operator (`%`)
    - Conditional Statements

**Status:** Solved
