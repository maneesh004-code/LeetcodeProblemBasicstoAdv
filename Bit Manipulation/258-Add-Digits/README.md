# LeetCode 258 – Add Digits

## Intuition
    We need to repeatedly add all the digits of a number until only a single digit remains.
    
    For example:
    
    `num = 38`
    
    - First sum: 3 + 8 = 11
    - Second sum: 1 + 1 = 2
    
    Final answer = **2**

## Approach
    1. Run a `while` loop as long as `num >= 10`.
    2. Initialize `sum = 0` to store the sum of digits.
    3. Use another `while` loop to extract each digit:
       - `num % 10` gives the last digit.
       - Add the digit to `sum`.
       - `num / 10` removes the last digit.
    4. After processing all digits, assign `sum` back to `num`.
    5. Repeat until `num` becomes a single-digit number.
    6. Return `num`.
    
    ## Example Dry Run
    
    **Input:** `num = 38`
    
    | Step | Calculation | Result |
    |---|---|---:|
    | 1 | 3 + 8 | 11 |
    | 2 | 1 + 1 | 2 |

    **Output:** `2`

## Complexity Analysis
    - **Time Complexity:** O(log n) – Each digit-summing operation takes time proportional to the number of digits. The total number of operations is bounded by O(log n).
    - **Space Complexity:** O(1) – Only a few variables are used.

## Key Concepts
    - While Loop
    - Modulus Operator (`%`)
    - Integer Division (`/`)
    - Digit Extraction
    - Repeated Digit Sum

**Status:** Solved
