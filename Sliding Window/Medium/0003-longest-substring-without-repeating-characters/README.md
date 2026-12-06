# [3. Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Sliding%20Window-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Sliding Window |
| **Secondary Topics** | `Hashing`, `Strings` |
| **LeetCode Tags** | `Hash Table` · `String` · `Sliding Window` |
| **Solution File** | [`0003-longest-substring-without-repeating-characters.java`](./0003-longest-substring-without-repeating-characters.java) |

---

## Problem Description

Given a string `s`, find the length of the **longest** **substring** without duplicate characters.

## Examples & Test Cases

**Example 1:**

```text
Input: s = "abcabcbb"
Output: 3
Explanation: The answer is "abc", with the length of 3. Note that "bca" and "cab" are also correct answers.
```

**Example 2:**

```text
Input: s = "bbbbb"
Output: 1
Explanation: The answer is "b", with the length of 1.
```

**Example 3:**

```text
Input: s = "pwwkew"
Output: 3
Explanation: The answer is "wke", with the length of 3.
Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.
```

### Raw Sample Test Cases
```text
"abcabcbb"
---
"bbbbb"
---
"pwwkew"
```

## Constraints

- `0 <= s.length <= 10^(5)`
- - `s` consists of English letters, digits, symbols and spaces.

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 5 ms |
| **Memory** | 45.4 MB |
| **Language** | Java |
| **Synced At** | 2026-12-06T06:29:01.279Z |

## Hints
<details>
<summary>Hint 1</summary>

There are less than 100 unique characters. We can check all substrings with length at most 100 for example. This is a good enough approximation.

</details>

---

[← Back to Repository Dashboard](../../../README.md)
