# [557. Reverse Words in a String III](https://leetcode.com/problems/reverse-words-in-a-string-iii/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-22c55e?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Two%20Pointers-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Easy |
| **Primary Topic** | Two Pointers |
| **Secondary Topics** | `Strings` |
| **LeetCode Tags** | `Two Pointers` · `String` |
| **Solution File** | [`0557-reverse-words-in-a-string-iii.java`](./0557-reverse-words-in-a-string-iii.java) |

---

## Problem Description

Given a string `s`, reverse the order of characters in each word within a sentence while still preserving whitespace and initial word order.

## Examples & Test Cases

**Example 1:**

```text
Input: s = "Let's take LeetCode contest"
Output: "s'teL ekat edoCteeL tsetnoc"
```

**Example 2:**

```text
Input: s = "Mr Ding"
Output: "rM gniD"
```

### Raw Sample Test Cases
```text
"Let's take LeetCode contest"
---
"Mr Ding"
```

## Constraints

- `1 <= s.length <= 5 * 10^(4)`
- - `s` contains printable **ASCII** characters.
- - `s` does not contain any leading or trailing spaces.
- - There is **at least one** word in `s`.
- - All the words in `s` are separated by a single space.

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(1)` *(estimated)* |
| **Runtime** | 6 ms (Beats 48.6%) |
| **Memory** | 46.6 MB (Beats 28.0%) |
| **Language** | Java |
| **Synced At** | 2027-01-01T08:15:13.340Z |

---

[← Back to Repository Dashboard](../../../README.md)
