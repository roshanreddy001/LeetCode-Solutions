# [202. Happy Number](https://leetcode.com/problems/happy-number/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-22c55e?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Two%20Pointers-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Easy |
| **Primary Topic** | Two Pointers |
| **Secondary Topics** | `Hashing`, `Math and Number Theory` |
| **LeetCode Tags** | `Hash Table` · `Math` · `Two Pointers` · `Floyd's Cycle Finding Algorithm` |
| **Solution File** | [`0202-happy-number.java`](./0202-happy-number.java) |

---

## Problem Description

Write an algorithm to determine if a number `n` is happy.

A **happy number** is a number defined by the following process:

	- Starting with any positive integer, replace the number by the sum of the squares of its digits.

	- Repeat the process until the number equals 1 (where it will stay), or it **loops endlessly in a cycle** which does not include 1.

	- Those numbers for which this process **ends in 1** are happy.

Return `true` *if* `n` *is a happy number, and* `false` *if not*.

## Examples & Test Cases

**Example 1:**

```text
Input: n = 19
Output: true
Explanation:
12 + 92 = 82
82 + 22 = 68
62 + 82 = 100
12 + 02 + 02 = 1
```

**Example 2:**

```text
Input: n = 2
Output: false
```

### Raw Sample Test Cases
```text
19
---
2
```

## Constraints

- `1 <= n <= 2^(31) - 1`

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 14 ms |
| **Memory** | 43.4 MB |
| **Language** | Java |
| **Synced At** | 2026-12-06T06:28:48.742Z |

---

[← Back to Repository Dashboard](../../../README.md)
