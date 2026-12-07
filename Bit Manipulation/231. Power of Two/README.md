# LeetCode 231 – Power of Two

## Intuition

    We need to check whether a given integer `n` is a power of two.
    
    A power of two is a number that can be obtained by multiplying 2 repeatedly.
    
    Examples: `1, 2, 4, 8, 16, 32, 64`.
    
    We can solve this problem by repeatedly dividing the number by 2.
    
    If the number is less than 1, it cannot be a power of two.
    
    If the number is divisible by 2, we keep dividing it by 2 until it becomes odd.
    
    If the final number becomes `1`, it is a power of two. Otherwise, it is not.

## Approach

    1. Check if `n < 1`. If true, return `false` because powers of two are always positive.
    2. Check if `n == 1`. If true, return `true` because 1 is \(2^0\).
    3. Run a while loop as long as `n % 2 == 0`.
    4. Divide `n` by 2 in each iteration using `n = n / 2`.
    5. After the loop, check whether `n == 1`.
    6. If true, return `true`; otherwise, return `false`.

## Complexity Analysis

    - **Time Complexity:** O(log n) – We repeatedly divide the number by 2 until it becomes odd.
    - **Space Complexity:** O(1) – We use only a constant amount of extra space.

## Key Concepts

    - While Loop
    - Modulus Operator (`%`)
    - Integer Division (`/`)
    - Number Properties
    - Power of Two

**Status:** Solved
