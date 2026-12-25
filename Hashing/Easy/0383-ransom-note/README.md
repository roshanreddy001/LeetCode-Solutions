# [383. Ransom Note](https://leetcode.com/problems/ransom-note/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-22c55e?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Hashing-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Easy |
| **Primary Topic** | Hashing |
| **Secondary Topics** | `Strings` |
| **LeetCode Tags** | `Hash Table` · `String` · `Counting` |
| **Solution File** | [`0383-ransom-note.java`](./0383-ransom-note.java) |

---

## Problem Description

Given two strings `ransomNote` and `magazine`, return `true`*if*`ransomNote`*can be constructed by using the letters from*`magazine`*and*`false`*otherwise*.

Each letter in `magazine` can only be used once in `ransomNote`.

## Examples & Test Cases

**Example 1:**

```text
Input: ransomNote = "a", magazine = "b"
Output: false
```

**Example 2:**

```text
Input: ransomNote = "aa", magazine = "ab"
Output: false
```

**Example 3:**

```text
Input: ransomNote = "aa", magazine = "aab"
Output: true
```

### Raw Sample Test Cases
```text
"a"
"b"
---
"aa"
"ab"
---
"aa"
"aab"
```

## Constraints

- `1 <= ransomNote.length, magazine.length <= 10^(5)`
- - `ransomNote` and `magazine` consist of lowercase English letters.

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 20 ms (Beats 18.3%) |
| **Memory** | 46.7 MB (Beats 21.6%) |
| **Language** | Java |
| **Synced At** | 2026-12-25T02:54:47.602Z |

---

[← Back to Repository Dashboard](../../../README.md)
