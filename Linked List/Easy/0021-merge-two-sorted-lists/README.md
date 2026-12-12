# [21. Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-22c55e?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Linked%20List-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Easy |
| **Primary Topic** | Linked List |
| **Secondary Topics** | `Recursion` |
| **LeetCode Tags** | `Linked List` · `Recursion` |
| **Solution File** | [`0021-merge-two-sorted-lists.java`](./0021-merge-two-sorted-lists.java) |

---

## Problem Description

You are given the heads of two sorted linked lists `list1` and `list2`.

Merge the two lists into one **sorted** list. The merged list must contain all the original nodes, with their links rearranged so that the values are in non-decreasing order.

Return *the head of the merged linked list*.

## Examples & Test Cases

**Example 1:**

![Problem Diagram](https://assets.leetcode.com/uploads/2020/10/03/merge_ex1.jpg)

```text
Input: list1 = [1,2,4], list2 = [1,3,4]
Output: [1,1,2,3,4,4]
```

**Example 2:**

```text
Input: list1 = [], list2 = []
Output: []
```

**Example 3:**

```text
Input: list1 = [], list2 = [0]
Output: [0]
```

### Raw Sample Test Cases
```text
[1,2,4]
[1,3,4]
---
[]
[]
---
[]
[0]
```

## Constraints

- The number of nodes in both lists is in the range `[0, 50]`.
- - `-100 <= Node.val <= 100`
- - Both `list1` and `list2` are sorted in **non-decreasing** order.

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 0 ms (Beats 100.0%) |
| **Memory** | 43.5 MB (Beats 84.1%) |
| **Language** | Java |
| **Synced At** | 2026-12-12T10:04:37.222Z |

---

[← Back to Repository Dashboard](../../../README.md)
