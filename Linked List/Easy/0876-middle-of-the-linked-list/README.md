# [876. Middle of the Linked List](https://leetcode.com/problems/middle-of-the-linked-list/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-22c55e?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Linked%20List-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Easy |
| **Primary Topic** | Linked List |
| **Secondary Topics** | `Two Pointers` |
| **LeetCode Tags** | `Linked List` · `Two Pointers` |
| **Solution File** | [`0876-middle-of-the-linked-list.java`](./0876-middle-of-the-linked-list.java) |

---

## Problem Description

Given the `head` of a singly linked list, return *the middle node of the linked list*.

If there are two middle nodes, return **the second middle** node.

## Examples & Test Cases

**Example 1:**

![Problem Diagram](https://assets.leetcode.com/uploads/2021/07/23/lc-midlist1.jpg)

```text
Input: head = [1,2,3,4,5]
Output: [3,4,5]
Explanation: The middle node of the list is node 3.
```

**Example 2:**

![Problem Diagram](https://assets.leetcode.com/uploads/2021/07/23/lc-midlist2.jpg)

```text
Input: head = [1,2,3,4,5,6]
Output: [4,5,6]
Explanation: Since the list has two middle nodes with values 3 and 4, we return the second one.
```

### Raw Sample Test Cases
```text
[1,2,3,4,5]
---
[1,2,3,4,5,6]
```

## Constraints

- The number of nodes in the list is in the range `[1, 100]`.
- - `1 <= Node.val <= 100`

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 0 ms (Beats 100.0%) |
| **Memory** | 42.6 MB (Beats 29.8%) |
| **Language** | Java |
| **Synced At** | 2026-12-08T06:44:01.405Z |

---

[← Back to Repository Dashboard](../../../README.md)
