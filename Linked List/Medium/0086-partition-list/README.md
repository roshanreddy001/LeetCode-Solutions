# [86. Partition List](https://leetcode.com/problems/partition-list/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Linked%20List-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Linked List |
| **Secondary Topics** | `Two Pointers` |
| **LeetCode Tags** | `Linked List` · `Two Pointers` |
| **Solution File** | [`0086-partition-list.java`](./0086-partition-list.java) |

---

## Problem Description

Given the `head` of a linked list and a value `x`, partition it such that all nodes **less than** `x` come before nodes **greater than or equal** to `x`.

You should **preserve** the original relative order of the nodes in each of the two partitions.

## Examples & Test Cases

**Example 1:**

![Problem Diagram](https://assets.leetcode.com/uploads/2021/01/04/partition.jpg)

```text
Input: head = [1,4,3,2,5,2], x = 3
Output: [1,2,2,4,3,5]
```

**Example 2:**

```text
Input: head = [2,1], x = 2
Output: [1,2]
```

### Raw Sample Test Cases
```text
[1,4,3,2,5,2]
3
---
[2,1]
2
```

## Constraints

- The number of nodes in the list is in the range `[0, 200]`.
- - `-100 <= Node.val <= 100`
- - `-200 <= x <= 200`

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 0 ms (Beats 100.0%) |
| **Memory** | 43.2 MB (Beats 77.5%) |
| **Language** | Java |
| **Synced At** | 2026-12-15T13:20:04.194Z |

---

[← Back to Repository Dashboard](../../../README.md)
