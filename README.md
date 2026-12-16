# Longest Valid Parentheses

## Problem
Find the length of the longest valid (well-formed) parentheses substring.

## Approaches

### 1. Brute Force
- Generate all possible even-length substrings.
- Check whether each substring is valid.
- Time Complexity: O(n³)
- Space Complexity: O(n)

### 2. Optimized Approach (Stack)
- Use a stack to store indexes.
- Calculate the maximum valid substring length.
- Time Complexity: O(n)
- Space Complexity: O(n)

## Example

**Input:** `)()())`

**Output:** `4`

**Explanation:** The longest valid substring is `()()`.

## Language
Java
