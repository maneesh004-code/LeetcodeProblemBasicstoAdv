# LeetCode 1979 – Find Greatest Common Divisor of Array

## Intuition
    We need to find the GCD (Greatest Common Divisor) of the smallest and largest numbers in the given array.
    
    GCD is the largest number that divides both numbers completely without leaving a remainder.
    
    We can use the **Euclidean Algorithm** to find the GCD efficiently.

## Approach
    1. Initialize `min` and `max` with the first element of the array.
    2. Traverse the array to find:
       - The smallest number (`min`).
       - The largest number (`max`).
    3. Apply the Euclidean Algorithm:
       - Calculate `max % min`.
       - If the remainder is not zero, update `max = min` and `min = remainder`.
       - Repeat until the remainder becomes zero.
    4. Return `min`, which contains the GCD.

## Example Dry Run

    **Input:** `nums = [2, 5, 6, 9, 10]`
    
    - Smallest number = 2
    - Largest number = 10
    
    GCD calculation:
    
    `10 % 2 = 0`
    
    Since the remainder is 0, the GCD is **2**.
    
    **Output:** `2`

## Complexity Analysis
    - **Time Complexity:** O(n + log(max)) – O(n) to find the smallest and largest numbers, followed by the Euclidean Algorithm.
    - **Space Complexity:** O(1) – Only a few variables are used.

## Key Concepts
    - Arrays
    - Minimum and Maximum
    - GCD (Greatest Common Divisor)
    - Euclidean Algorithm
    - Modulus Operator (`%`)

**Status:** Solved
