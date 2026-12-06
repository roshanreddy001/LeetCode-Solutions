# [1281. Subtract the Product and Sum of Digits of an Integer](https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-22c55e?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Math%20and%20Number%20Theory-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-C%2B%2B-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Easy |
| **Primary Topic** | Math and Number Theory |
| **Secondary Topics** | None |
| **LeetCode Tags** | `Math` |
| **Solution File** | [`1281-subtract-the-product-and-sum-of-digits-of-an-integer.cpp`](./1281-subtract-the-product-and-sum-of-digits-of-an-integer.cpp) |

---

## Problem Description

Given an integer number `n`, return the difference between the product of its digits and the sum of its digits.

## Examples & Test Cases

**Example 1:**

```text
Input: n = 234
Output: 15 
Explanation: 
Product of digits = 2 * 3 * 4 = 24 
Sum of digits = 2 + 3 + 4 = 9 
Result = 24 - 9 = 15
```

**Example 2:**

```text
Input: n = 4421
Output: 21
Explanation: 
Product of digits = 4 * 4 * 2 * 1 = 32 
Sum of digits = 4 + 4 + 2 + 1 = 11 
Result = 32 - 11 = 21
```

### Raw Sample Test Cases
```text
234
---
4421
```

## Constraints

- `1 <= n <= 10^5`

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(1)` *(estimated)* |
| **Runtime** | 0 ms |
| **Memory** | 7.9 MB |
| **Language** | C++ |
| **Synced At** | 2026-12-06T06:29:20.284Z |

## Hints
<details>
<summary>Hint 1</summary>

How to compute all digits of the number ?

</details>

<details>
<summary>Hint 2</summary>

Use modulus operator (%) to compute the last digit.

</details>

<details>
<summary>Hint 3</summary>

Generalise modulus operator idea to compute all digits.

</details>

---

[← Back to Repository Dashboard](../../../README.md)
