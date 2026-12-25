# [1207. Unique Number of Occurrences](https://leetcode.com/problems/unique-number-of-occurrences/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-22c55e?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Hashing-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Easy |
| **Primary Topic** | Hashing |
| **Secondary Topics** | `Arrays` |
| **LeetCode Tags** | `Array` · `Hash Table` |
| **Solution File** | [`1207-unique-number-of-occurrences.java`](./1207-unique-number-of-occurrences.java) |

---

## Problem Description

Given an array of integers `arr`, return `true` *if the number of occurrences of each value in the array is **unique** or*`false`*otherwise*.

## Examples & Test Cases

**Example 1:**

```text
Input: arr = [1,2,2,1,1,3]
Output: true
Explanation: The value 1 has 3 occurrences, 2 has 2 and 3 has 1. No two values have the same number of occurrences.
```

**Example 2:**

```text
Input: arr = [1,2]
Output: false
```

**Example 3:**

```text
Input: arr = [-3,0,1,-3,1,1,1,-3,10,0]
Output: true
```

### Raw Sample Test Cases
```text
[1,2,2,1,1,3]
---
[1,2]
---
[-3,0,1,-3,1,1,1,-3,10,0]
```

## Constraints

- `1 <= arr.length <= 1000`
- - `-1000 <= arr[i] <= 1000`

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 2 ms (Beats 99.0%) |
| **Memory** | 43.1 MB (Beats 48.9%) |
| **Language** | Java |
| **Synced At** | 2026-12-25T03:12:24.500Z |

## Hints
<details>
<summary>Hint 1</summary>

Find the number of occurrences of each element in the array using a hash map.

</details>

<details>
<summary>Hint 2</summary>

Iterate through the hash map and check if there is a repeated value.

</details>

---

[← Back to Repository Dashboard](../../../README.md)
