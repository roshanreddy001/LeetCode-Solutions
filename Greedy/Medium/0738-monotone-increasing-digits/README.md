# [738. Monotone Increasing Digits](https://leetcode.com/problems/monotone-increasing-digits/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Greedy-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Greedy |
| **Secondary Topics** | `Math and Number Theory` |
| **LeetCode Tags** | `Math` · `Greedy` |
| **Solution File** | [`0738-monotone-increasing-digits.java`](./0738-monotone-increasing-digits.java) |

---

## Problem Description

An integer has **monotone increasing digits** if and only if each pair of adjacent digits `x` and `y` satisfy `x <= y`.

Given an integer `n`, return *the largest number that is less than or equal to*`n`*with **monotone increasing digits***.

## Examples & Test Cases

**Example 1:**

```text
Input: n = 10
Output: 9
```

**Example 2:**

```text
Input: n = 1234
Output: 1234
```

**Example 3:**

```text
Input: n = 332
Output: 299
```

### Raw Sample Test Cases
```text
10
---
1234
---
332
```

## Constraints

- `0 <= n <= 10^(9)`

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(1)` *(estimated)* |
| **Runtime** | 1 ms (Beats 100.0%) |
| **Memory** | 42.4 MB (Beats 6.6%) |
| **Language** | Java |
| **Synced At** | 2026-12-30T15:28:45.801Z |

## Hints
<details>
<summary>Hint 1</summary>

Build the answer digit by digit, adding the largest possible one that would make the number still less than or equal to N.

</details>

---

[← Back to Repository Dashboard](../../../README.md)
