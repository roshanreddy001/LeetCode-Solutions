# [445. Add Two Numbers II](https://leetcode.com/problems/add-two-numbers-ii/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Linked%20List-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Linked List |
| **Secondary Topics** | `Stack`, `Math and Number Theory` |
| **LeetCode Tags** | `Linked List` · `Math` · `Stack` |
| **Solution File** | [`0445-add-two-numbers-ii.java`](./0445-add-two-numbers-ii.java) |

---

## Problem Description

You are given two **non-empty** linked lists representing two non-negative integers. The most significant digit comes first and each of their nodes contains a single digit. Add the two numbers and return the sum as a linked list.

You may assume the two numbers do not contain any leading zero, except the number 0 itself.

## Examples & Test Cases

**Example 1:**

![Problem Diagram](https://assets.leetcode.com/uploads/2021/04/09/sumii-linked-list.jpg)

```text
Input: l1 = [7,2,4,3], l2 = [5,6,4]
Output: [7,8,0,7]
```

**Example 2:**

```text
Input: l1 = [2,4,3], l2 = [5,6,4]
Output: [8,0,7]
```

**Example 3:**

```text
Input: l1 = [0], l2 = [0]
Output: [0]
```

### Raw Sample Test Cases
```text
[7,2,4,3]
[5,6,4]
---
[2,4,3]
[5,6,4]
---
[0]
[0]
```

## Constraints

- The number of nodes in each linked list is in the range `[1, 100]`.
- - `0 <= Node.val <= 9`
- - It is guaranteed that the list represents a number that does not have leading zeros.

**Follow up:** Could you solve it without reversing the input lists?

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 3 ms (Beats 95.7%) |
| **Memory** | 46.2 MB (Beats 25.7%) |
| **Language** | Java |
| **Synced At** | 2026-12-18T10:55:35.293Z |

---

[← Back to Repository Dashboard](../../../README.md)
