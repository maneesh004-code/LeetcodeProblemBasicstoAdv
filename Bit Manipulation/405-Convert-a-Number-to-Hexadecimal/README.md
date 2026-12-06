# LeetCode 405 – Convert a Number to Hexadecimal

## Intuition

We need to convert a given 32-bit integer into its hexadecimal representation.

A hexadecimal number uses 16 characters: `0-9` and `a-f`.

We can use the bitwise AND operator (`&`) with `15` to extract the last 4 bits of the number. These 4 bits represent one hexadecimal digit.

Then, we use `hex.charAt(digit)` to get the corresponding hexadecimal character and append it to the result.

After that, we use the unsigned right shift operator (`>>>`) to move the number 4 bits to the right and repeat the process until all hexadecimal digits are extracted.

For negative numbers, the unsigned right shift operator helps us handle the 32-bit two's complement representation.

## Approach

1. Check if `num == 0`. If true, return `"0"`.
2. Create a string containing all hexadecimal characters: `"0123456789abcdef"`.
3. Initialize a `StringBuilder` to store the hexadecimal digits.
4. Run a for loop for a maximum of 8 iterations or until `num` becomes 0.
5. Use `num & 15` to extract the last 4 bits.
6. Use `hex.charAt(digit)` to get the corresponding hexadecimal character.
7. Append the character to the `StringBuilder`.
8. Use `num = num >>> 4` to shift the number 4 bits to the right.
9. Finally, reverse the result and return it as a string.

## Complexity Analysis

- **Time Complexity:** O(1) – A 32-bit integer requires at most 8 hexadecimal digits, so the loop runs at most 8 times.
- **Space Complexity:** O(1) – We use a `StringBuilder` that stores at most 8 hexadecimal characters.

## Key Concepts

- Bitwise AND (`&`)
- Unsigned Right Shift (`>>>`)
- Two's Complement
- Binary Representation
- Hexadecimal Number System
- StringBuilder

**Status:** Solved
