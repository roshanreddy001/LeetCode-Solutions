# [25. Reverse Nodes in k-Group](https://leetcode.com/problems/reverse-nodes-in-k-group/)

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-ef4444?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Linked%20List-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Hard |
| **Primary Topic** | Linked List |
| **Secondary Topics** | `Recursion` |
| **LeetCode Tags** | `Linked List` · `Recursion` |
| **Solution File** | [`0025-reverse-nodes-in-k-group.java`](./0025-reverse-nodes-in-k-group.java) |

---

## Problem Description

Given the `head` of a linked list, reverse the nodes of the list `k` at a time, and return *the modified list*.

`k` is a positive integer and is less than or equal to the length of the linked list. If the number of nodes is not a multiple of `k` then left-out nodes, in the end, should remain as it is.

You may not alter the values in the list's nodes, only nodes themselves may be changed.

## Examples & Test Cases

**Example 1:**

![Problem Diagram](https://assets.leetcode.com/uploads/2020/10/03/reverse_ex1.jpg)

```text
Input: head = [1,2,3,4,5], k = 2
Output: [2,1,4,3,5]
```

**Example 2:**

![Problem Diagram](https://assets.leetcode.com/uploads/2020/10/03/reverse_ex2.jpg)

```text
Input: head = [1,2,3,4,5], k = 3
Output: [3,2,1,4,5]
```

### Raw Sample Test Cases
```text
[1,2,3,4,5]
2
---
[1,2,3,4,5]
3
```

## Constraints

- The number of nodes in the list is `n`.
- - `1 <= k <= n <= 5000`
- - `0 <= Node.val <= 1000`

**Follow-up:** Can you solve the problem in `O(1)` extra memory space?

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n^2)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 0 ms (Beats 100.0%) |
| **Memory** | 45.7 MB (Beats 69.3%) |
| **Language** | Java |
| **Synced At** | 2026-12-14T13:43:48.068Z |

---

[← Back to Repository Dashboard](../../../README.md)
