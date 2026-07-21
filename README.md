# Longest Valid Parentheses

A Java solution to the "Longest Valid Parentheses" problem.

## Problem Description
Given a string containing just the characters `'('` and `')'`, return the length of the longest valid (well-formed) parentheses substring.

## Solution Approach
This solution uses a two-pass counter-based approach:
1. **Left-to-Right Pass**: Keep track of `left` and `right` parentheses counters. If `left == right`, update the maximum valid length. If `right > left`, reset counters.
2. **Right-to-Left Pass**: Keep track of `left` and `right` parentheses counters. If `left == right`, update the maximum valid length. If `left > right`, reset counters.

Time Complexity: **O(N)**  
Space Complexity: **O(1)**
