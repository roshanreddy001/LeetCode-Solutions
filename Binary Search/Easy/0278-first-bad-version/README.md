# [278. First Bad Version](https://leetcode.com/problems/first-bad-version/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-22c55e?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Binary%20Search-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Easy |
| **Primary Topic** | Binary Search |
| **Secondary Topics** | None |
| **LeetCode Tags** | `Binary Search` · `Interactive` |
| **Solution File** | [`0278-first-bad-version.java`](./0278-first-bad-version.java) |

---

## Problem Description

You are a product manager and currently leading a team to develop a new product. Unfortunately, the latest version of your product fails the quality check. Since each version is developed based on the previous version, all the versions after a bad version are also bad.

Suppose you have `n` versions `[1, 2, ..., n]` and you want to find out the first bad one, which causes all the following ones to be bad.

You are given an API `bool isBadVersion(version)` which returns whether `version` is bad. Implement a function to find the first bad version. You should minimize the number of calls to the API.

## Examples & Test Cases

**Example 1:**

```text
Input: n = 5, bad = 4
Output: 4
Explanation:
call isBadVersion(3) -> false
call isBadVersion(5) -> true
call isBadVersion(4) -> true
Then 4 is the first bad version.
```

**Example 2:**

```text
Input: n = 1, bad = 1
Output: 1
```

### Raw Sample Test Cases
```text
5
4
---
1
1
```

## Constraints

- `1 <= bad <= n <= 2^(31) - 1`

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(log n)` *(estimated)* |
| **Space Complexity** | `O(1)` *(estimated)* |
| **Runtime** | 13 ms |
| **Memory** | 42 MB |
| **Language** | Java |
| **Synced At** | 2026-12-06T06:28:52.821Z |

---

[← Back to Repository Dashboard](../../../README.md)
