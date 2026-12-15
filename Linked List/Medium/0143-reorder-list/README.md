# [143. Reorder List](https://leetcode.com/problems/reorder-list/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Linked%20List-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Linked List |
| **Secondary Topics** | `Two Pointers`, `Stack`, `Recursion` |
| **LeetCode Tags** | `Linked List` · `Two Pointers` · `Stack` · `Recursion` |
| **Solution File** | [`0143-reorder-list.java`](./0143-reorder-list.java) |

---

## Problem Description

You are given the head of a singly linked-list. The list can be represented as:

```text
L0 &rarr; L1 &rarr; &hellip; &rarr; Ln - 1 &rarr; Ln
```

*Reorder the list to be on the following form:*

```text
L0 &rarr; Ln &rarr; L1 &rarr; Ln - 1 &rarr; L2 &rarr; Ln - 2 &rarr; &hellip;
```

You may not modify the values in the list's nodes. Only nodes themselves may be changed.

## Examples & Test Cases

**Example 1:**

![Problem Diagram](https://assets.leetcode.com/uploads/2021/03/04/reorder1linked-list.jpg)

```text
Input: head = [1,2,3,4]
Output: [1,4,2,3]
```

**Example 2:**

![Problem Diagram](https://assets.leetcode.com/uploads/2021/03/09/reorder2-linked-list.jpg)

```text
Input: head = [1,2,3,4,5]
Output: [1,5,2,4,3]
```

### Raw Sample Test Cases
```text
[1,2,3,4]
---
[1,2,3,4,5]
```

## Constraints

- The number of nodes in the list is in the range `[1, 5 * 10^(4)]`.
- - `1 <= Node.val <= 1000`

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 2 ms (Beats 94.5%) |
| **Memory** | 49 MB (Beats 17.7%) |
| **Language** | Java |
| **Synced At** | 2026-12-15T13:56:30.941Z |

---

[← Back to Repository Dashboard](../../../README.md)
