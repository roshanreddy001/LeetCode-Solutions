# [328. Odd Even Linked List](https://leetcode.com/problems/odd-even-linked-list/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Linked%20List-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Linked List |
| **Secondary Topics** | None |
| **LeetCode Tags** | `Linked List` |
| **Solution File** | [`0328-odd-even-linked-list.java`](./0328-odd-even-linked-list.java) |

---

## Problem Description

Given the `head` of a singly linked list, group all the nodes with odd indices together followed by the nodes with even indices, and return *the reordered list*.

The **first** node is considered **odd**, and the **second** node is **even**, and so on.

Note that the relative order inside both the even and odd groups should remain as it was in the input.

You must solve the problem in `O(1)` extra space complexity and `O(n)` time complexity.

## Examples & Test Cases

**Example 1:**

![Problem Diagram](https://assets.leetcode.com/uploads/2021/03/10/oddeven-linked-list.jpg)

```text
Input: head = [1,2,3,4,5]
Output: [1,3,5,2,4]
```

**Example 2:**

![Problem Diagram](https://assets.leetcode.com/uploads/2021/03/10/oddeven2-linked-list.jpg)

```text
Input: head = [2,1,3,5,6,4,7]
Output: [2,3,6,7,1,5,4]
```

### Raw Sample Test Cases
```text
[1,2,3,4,5]
---
[2,1,3,5,6,4,7]
```

## Constraints

- The number of nodes in the linked list is in the range `[0, 10^(4)]`.
- - `-10^(6) <= Node.val <= 10^(6)`

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 0 ms (Beats 100.0%) |
| **Memory** | 45.8 MB (Beats 50.0%) |
| **Language** | Java |
| **Synced At** | 2026-12-14T16:03:20.443Z |

---

[← Back to Repository Dashboard](../../../README.md)
