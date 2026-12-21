# [509. Fibonacci Number](https://leetcode.com/problems/fibonacci-number/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-22c55e?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Recursion-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Easy |
| **Primary Topic** | Recursion |
| **Secondary Topics** | `Math and Number Theory`, `Dynamic Programming` |
| **LeetCode Tags** | `Math` · `Dynamic Programming` · `Recursion` · `Memoization` |
| **Solution File** | [`0509-fibonacci-number.java`](./0509-fibonacci-number.java) |

---

## Problem Description

The **Fibonacci numbers**, commonly denoted `F(n)` form a sequence, called the **Fibonacci sequence**, such that each number is the sum of the two preceding ones, starting from `0` and `1`. That is,

```text
F(0) = 0, F(1) = 1
F(n) = F(n - 1) + F(n - 2), for n > 1.
```

Given `n`, calculate `F(n)`.

## Examples & Test Cases

**Example 1:**

```text
Input: n = 2
Output: 1
Explanation: F(2) = F(1) + F(0) = 1 + 0 = 1.
```

**Example 2:**

```text
Input: n = 3
Output: 2
Explanation: F(3) = F(2) + F(1) = 1 + 1 = 2.
```

**Example 3:**

```text
Input: n = 4
Output: 3
Explanation: F(4) = F(3) + F(2) = 2 + 1 = 3.
```

### Raw Sample Test Cases
```text
2
---
3
---
4
```

## Constraints

- `0 <= n <= 30`

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(1)` *(estimated)* |
| **Space Complexity** | `O(h)` *(estimated recursion stack)* |
| **Runtime** | 10 ms (Beats 24.3%) |
| **Memory** | 41.6 MB (Beats 31.6%) |
| **Language** | Java |
| **Synced At** | 2026-12-21T15:30:48.581Z |

---

[← Back to Repository Dashboard](../../../README.md)
