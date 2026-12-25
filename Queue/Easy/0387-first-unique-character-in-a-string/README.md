# [387. First Unique Character in a String](https://leetcode.com/problems/first-unique-character-in-a-string/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-22c55e?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Queue-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Easy |
| **Primary Topic** | Queue |
| **Secondary Topics** | `Hashing`, `Strings` |
| **LeetCode Tags** | `Hash Table` · `String` · `Queue` · `Counting` |
| **Solution File** | [`0387-first-unique-character-in-a-string.java`](./0387-first-unique-character-in-a-string.java) |

---

## Problem Description

Given a string `s`, find the **first** non-repeating character in it and return its index. If it **does not** exist, return `-1`.

## Examples & Test Cases

**Example 1:**

**Input:** s = "leetcode"

**Output:** 0

**Explanation:**

The character `'l'` at index 0 is the first character that does not occur at any other index.

**Example 2:**

**Input:** s = "loveleetcode"

**Output:** 2

**Example 3:**

**Input:** s = "aabb"

**Output:** -1

### Raw Sample Test Cases
```text
"leetcode"
---
"loveleetcode"
---
"aabb"
```

## Constraints

- `1 <= s.length <= 10^(5)`
- - `s` consists of only lowercase English letters.

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 48 ms (Beats 5.9%) |
| **Memory** | 46.4 MB (Beats 57.6%) |
| **Language** | Java |
| **Synced At** | 2026-12-25T14:29:27.259Z |

---

[← Back to Repository Dashboard](../../../README.md)
