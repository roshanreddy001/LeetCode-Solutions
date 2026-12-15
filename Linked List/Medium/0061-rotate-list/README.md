# [61. Rotate List](https://leetcode.com/problems/rotate-list/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Linked%20List-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Linked List |
| **Secondary Topics** | `Two Pointers` |
| **LeetCode Tags** | `Linked List` · `Two Pointers` |
| **Solution File** | [`0061-rotate-list.java`](./0061-rotate-list.java) |

---

## Problem Description

Given the `head` of a linked list, rotate the list to the right by `k` places.

## Examples & Test Cases

**Example 1:**

![Problem Diagram](https://assets.leetcode.com/uploads/2020/11/13/rotate1.jpg)

```text
Input: head = [1,2,3,4,5], k = 2
Output: [4,5,1,2,3]
```

**Example 2:**

![Problem Diagram](https://assets.leetcode.com/uploads/2020/11/13/roate2.jpg)

```text
Input: head = [0,1,2], k = 4
Output: [2,0,1]
```

### Raw Sample Test Cases
```text
[1,2,3,4,5]
2
---
[0,1,2]
4
```

## Constraints

- The number of nodes in the list is in the range `[0, 500]`.
- - `-100 <= Node.val <= 100`
- - `0 <= k <= 2 * 10^(9)`

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n^2)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 3 ms (Beats 2.1%) |
| **Memory** | 44.3 MB (Beats 9.6%) |
| **Language** | Java |
| **Synced At** | 2026-12-15T11:56:21.825Z |

---

[← Back to Repository Dashboard](../../../README.md)
