# [2. Add Two Numbers](https://leetcode.com/problems/add-two-numbers/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Linked%20List-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Linked List |
| **Secondary Topics** | `Recursion`, `Math and Number Theory` |
| **LeetCode Tags** | `Linked List` · `Math` · `Recursion` |
| **Solution File** | [`0002-add-two-numbers.java`](./0002-add-two-numbers.java) |

---

## Problem Description

You are given two **non-empty** linked lists representing two non-negative integers. The digits are stored in **reverse order**, and each of their nodes contains a single digit. Add the two numbers and return the sum as a linked list.

You may assume the two numbers do not contain any leading zero, except the number 0 itself.

## Examples & Test Cases

**Example 1:**

![Problem Diagram](https://assets.leetcode.com/uploads/2020/10/02/addtwonumber1.jpg)

```text
Input: l1 = [2,4,3], l2 = [5,6,4]
Output: [7,0,8]
Explanation: 342 + 465 = 807.
```

**Example 2:**

```text
Input: l1 = [0], l2 = [0]
Output: [0]
```

**Example 3:**

```text
Input: l1 = [9,9,9,9,9,9,9], l2 = [9,9,9,9]
Output: [8,9,9,9,0,0,0,1]
```

### Raw Sample Test Cases
```text
[2,4,3]
[5,6,4]
---
[0]
[0]
---
[9,9,9,9,9,9,9]
[9,9,9,9]
```

## Constraints

- The number of nodes in each linked list is in the range `[1, 100]`.
- - `0 <= Node.val <= 9`
- - It is guaranteed that the list represents a number that does not have leading zeros.

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 2 ms (Beats 99.6%) |
| **Memory** | 46.4 MB (Beats 8.7%) |
| **Language** | Java |
| **Synced At** | 2026-12-18T10:10:08.088Z |

---

[← Back to Repository Dashboard](../../../README.md)
