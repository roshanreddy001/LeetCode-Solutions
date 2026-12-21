# [20. Valid Parentheses](https://leetcode.com/problems/valid-parentheses/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-22c55e?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Stack-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Easy |
| **Primary Topic** | Stack |
| **Secondary Topics** | `Strings` |
| **LeetCode Tags** | `String` · `Stack` · `Bracket Sequences` |
| **Solution File** | [`0020-valid-parentheses.java`](./0020-valid-parentheses.java) |

---

## Problem Description

Given a string `s` containing just the characters `'('`, `')'`, `'{'`, `'}'`, `'['` and `']'`, determine if the input string is valid.

An input string is valid if:

	- Open brackets must be closed by the same type of brackets.

	- Open brackets must be closed in the correct order.

	- Every close bracket has a corresponding open bracket of the same type.

## Examples & Test Cases

**Example 1:**

**Input:** s = "()"

**Output:** true

**Example 2:**

**Input:** s = "()[]{}"

**Output:** true

**Example 3:**

**Input:** s = "(]"

**Output:** false

**Example 4:**

**Input:** s = "([])"

**Output:** true

**Example 5:**

**Input:** s = "([)]"

**Output:** false

### Raw Sample Test Cases
```text
"()"
---
"()[]{}"
---
"(]"
---
"([])"
---
"([)]"
```

## Constraints

- `1 <= s.length <= 10^(4)`
- - `s` consists of parentheses only `'()[]{}'`.

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(1)` *(estimated)* |
| **Runtime** | 4 ms (Beats 56.0%) |
| **Memory** | 43.3 MB (Beats 5.8%) |
| **Language** | Java |
| **Synced At** | 2026-12-21T05:59:48.735Z |

## Hints
<details>
<summary>Hint 1</summary>

Use a stack of characters.

</details>

<details>
<summary>Hint 2</summary>

When you encounter an opening bracket, push it to the top of the stack.

</details>

<details>
<summary>Hint 3</summary>

When you encounter a closing bracket, check if the top of the stack was the opening for it. If yes, pop it from the stack. Otherwise, return false.

</details>

---

[← Back to Repository Dashboard](../../../README.md)
