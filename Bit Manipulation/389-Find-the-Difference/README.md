# LeetCode 389 – Find the Difference

## Intuition

    The string `t` contains all characters of string `s` plus one extra character.
    
    We can use the XOR (`^`) operator to find the extra character.
    
    The XOR of two same characters is `0`. When we XOR all characters of both strings, the common characters cancel each other, and only the extra character remains.

## Approach

    1. Initialize a character variable `ans = 0`.
    2. Traverse string `s` and XOR each character with `ans`.
    3. Traverse string `t` and XOR each character with `ans`.
    4. All common characters cancel each other because `a ^ a = 0`.
    5. The remaining character is the extra character.
    6. Return `ans`.

## Complexity Analysis

    - **Time Complexity:** O(n) – We traverse both strings once, where `n` is the length of `s`.
    - **Space Complexity:** O(1) – Only one extra variable is used.

## Key Concepts

    - Bit Manipulation
    - XOR (`^`)
    - String Traversal
    - Character Handling

**Status:** Solved
