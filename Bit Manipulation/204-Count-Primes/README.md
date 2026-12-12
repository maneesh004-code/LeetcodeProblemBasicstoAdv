# LeetCode 204 – Count Primes

## Intuition

    The goal is to count the number of prime numbers strictly less than `n`.
    
    We can use the **Sieve of Eratosthenes** algorithm to find prime numbers efficiently.
    
    Instead of checking every number individually, we mark the multiples of each prime number as `false` because they are not prime.
    
    The numbers that remain `true` are prime numbers.

## Approach

    1. If `n <= 2`, return `0` because there are no prime numbers less than 2.
    2. Create a boolean array of size `n`.
    3. Mark all numbers from `2` to `n - 1` as `true`.
    4. Start checking from `2`.
    5. If `prime[i]` is `true`, mark all its multiples starting from `i * i` as `false`.
    6. Continue this process while `i * i < n`.
    7. Traverse the array and count all numbers that are still `true`.
    8. Return the total count.

## Complexity Analysis

    - **Time Complexity:** O(n log log n) – We mark the multiples of prime numbers using the Sieve of Eratosthenes.
    - **Space Complexity:** O(n) – We use a boolean array of size `n`.

## Key Concepts

    - Prime Numbers
    - Sieve of Eratosthenes
    - Boolean Array
    - Nested Loops
    - Number Theory

**Status:** Solved
