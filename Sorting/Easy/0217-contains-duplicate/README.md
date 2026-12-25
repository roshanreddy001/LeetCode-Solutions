# [217. Contains Duplicate](https://leetcode.com/problems/contains-duplicate/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-22c55e?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Sorting-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Easy |
| **Primary Topic** | Sorting |
| **Secondary Topics** | `Hashing`, `Arrays` |
| **LeetCode Tags** | `Array` · `Hash Table` · `Sorting` |
| **Solution File** | [`0217-contains-duplicate.java`](./0217-contains-duplicate.java) |

---

## Problem Description

Given an integer array `nums`, return `true` if any value appears **at least twice** in the array, and return `false` if every element is distinct.

## Examples & Test Cases

**Example 1:**

**Input:** nums = [1,2,3,1]

**Output:** true

**Explanation:**

The element 1 occurs at the indices 0 and 3.

**Example 2:**

**Input:** nums = [1,2,3,4]

**Output:** false

**Explanation:**

All elements are distinct.

**Example 3:**

**Input:** nums = [1,1,1,3,3,4,3,2,4,2]

**Output:** true

### Raw Sample Test Cases
```text
[1,2,3,1]
---
[1,2,3,4]
---
[1,1,1,3,3,4,3,2,4,2]
```

## Constraints

- `1 <= nums.length <= 10^(5)`
- - `-10^(9) <= nums[i] <= 10^(9)`

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 43 ms (Beats 5.2%) |
| **Memory** | 110 MB (Beats 8.7%) |
| **Language** | Java |
| **Synced At** | 2026-12-25T02:29:50.110Z |

---

[← Back to Repository Dashboard](../../../README.md)
