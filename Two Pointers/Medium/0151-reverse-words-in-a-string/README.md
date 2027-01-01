# [151. Reverse Words in a String](https://leetcode.com/problems/reverse-words-in-a-string/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Two%20Pointers-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Two Pointers |
| **Secondary Topics** | `Strings` |
| **LeetCode Tags** | `Two Pointers` · `String` |
| **Solution File** | [`0151-reverse-words-in-a-string.java`](./0151-reverse-words-in-a-string.java) |

---

## Problem Description

Given an input string `s`, reverse the order of the **words**.

A **word** is defined as a sequence of non-space characters. The **words** in `s` will be separated by at least one space.

Return *a string of the words in reverse order concatenated by a single space.*

**Note** that `s` may contain leading or trailing spaces or multiple spaces between two words. The returned string should only have a single space separating the words. Do not include any extra spaces.

## Examples & Test Cases

**Example 1:**

```text
Input: s = "the sky is blue"
Output: "blue is sky the"
```

**Example 2:**

```text
Input: s = "  hello world  "
Output: "world hello"
Explanation: Your reversed string should not contain leading or trailing spaces.
```

**Example 3:**

```text
Input: s = "a good   example"
Output: "example good a"
Explanation: You need to reduce multiple spaces between two words to a single space in the reversed string.
```

### Raw Sample Test Cases
```text
"the sky is blue"
---
"  hello world  "
---
"a good   example"
```

## Constraints

- `1 <= s.length <= 10^(4)`
- - `s` contains English letters (upper-case and lower-case), digits, and spaces `' '`.
- - There is **at least one** word in `s`.
- *Follow-up: **If the string data type is mutable in your language, can you solve it **in-place** with `O(1)` extra space?

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(1)` *(estimated)* |
| **Runtime** | 8 ms (Beats 42.9%) |
| **Memory** | 43.8 MB (Beats 57.3%) |
| **Language** | Java |
| **Synced At** | 2027-01-01T08:21:41.536Z |

---

[← Back to Repository Dashboard](../../../README.md)
