# LeetCode 914 – X of a Kind in a Deck of Cards

## Intuition
    We need to check whether the cards can be divided into groups where:
    
    - Every group contains exactly `X` cards.
    - Every card in a group has the same number.
    - `X` must be greater than or equal to 2.
    
    To solve this, we count the frequency of each number and find the GCD (Greatest Common Divisor) of all non-zero frequencies.
    
    If the GCD is at least 2, we can divide the cards into valid groups.

## Approach
    1. Create an integer array `freq` of size 10000 to store the frequency of each card.
    2. Traverse the `deck` array and increase the frequency of every number.
    3. Initialize `gcd = 0`.
    4. Traverse the frequency array:
       - Ignore frequencies equal to 0.
       - If `gcd == 0`, assign the current frequency to `gcd`.
       - Otherwise, calculate the GCD of the current `gcd` and frequency using the Euclidean Algorithm.
    5. After checking all frequencies, verify whether `gcd >= 2`.
    6. If true, return `true`; otherwise, return `false`.

## Example Dry Run

    **Input:** `deck = [1, 2, 3, 4, 4, 3, 2, 1]`
    
    **Step 1: Count frequencies**
    
    | Card | Frequency |
    |---|---:|
    | 1 | 2 |
    | 2 | 2 |
    | 3 | 2 |
    | 4 | 2 |
    
    **Step 2: Find GCD**

    GCD(2, 2, 2, 2) = 2
    
    **Step 3: Check group size**
    
    Since `gcd >= 2`, the condition is true.
    
    **Output:** `true`
    
    We can create groups of size 2:
    - [1, 1]
    - [2, 2]
    - [3, 3]
    - [4, 4]

## Complexity Analysis
    - **Time Complexity:** O(n + 10000 × log n) – We count the card frequencies and calculate the GCD of the non-zero frequencies.
    - **Space Complexity:** O(1) – The frequency array has a fixed size of 10000.

## Key Concepts
    - Arrays
    - Frequency Counting
    - GCD (Greatest Common Divisor)
    - Euclidean Algorithm
    - Modulus Operator (`%`)

**Status:** Solved
