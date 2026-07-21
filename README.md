# Longest Valid Parentheses

A Java solution to the "Longest Valid Parentheses" problem.

## Problem Description
Given a string containing just the characters `'('` and `')'`, return the length of the longest valid (well-formed) parentheses substring.

### Examples

#### Example 1:
- **Input**: `s = "(()"`
- **Output**: `2`
- **Explanation**: The longest valid parentheses substring is `"()"`.

#### Example 2:
- **Input**: `s = ")()())"`
- **Output**: `4`
- **Explanation**: The longest valid parentheses substring is `"()()"`.

#### Example 3:
- **Input**: `s = ""`
- **Output**: `0`

### Constraints:
- `0 <= s.length <= 3 * 10^4`
- `s[i]` is `'('` or `')'`.

## Solution Approach
This solution uses a two-pass counter-based approach:
1. **Left-to-Right Pass**: Keep track of `left` and `right` parentheses counters. If `left == right`, update the maximum valid length. If `right > left`, reset counters.
2. **Right-to-Left Pass**: Keep track of `left` and `right` parentheses counters. If `left == right`, update the maximum valid length. If `left > right`, reset counters.

### Complexity Analysis
- **Time Complexity**: **O(N)** — We iterate through the string exactly twice.
- **Space Complexity**: **O(1)** — Only a few integer counters are used, requiring no extra memory.
