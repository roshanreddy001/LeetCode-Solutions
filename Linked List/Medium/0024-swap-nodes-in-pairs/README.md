# [24. Swap Nodes in Pairs](https://leetcode.com/problems/swap-nodes-in-pairs/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Linked%20List-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Linked List |
| **Secondary Topics** | `Recursion` |
| **LeetCode Tags** | `Linked List` · `Recursion` |
| **Solution File** | [`0024-swap-nodes-in-pairs.java`](./0024-swap-nodes-in-pairs.java) |

---

## Problem Description

Given a linked list, swap every two adjacent nodes and return its head. You must solve the problem without modifying the values in the list's nodes (i.e., only nodes themselves may be changed.)

## Examples & Test Cases

**Example 1:**

**Input:** head = [1,2,3,4]

**Output:** [2,1,4,3]

**Explanation:**

![Problem Diagram](https://assets.leetcode.com/uploads/2020/10/03/swap_ex1.jpg)

**Example 2:**

**Input:** head = []

**Output:** []

**Example 3:**

**Input:** head = [1]

**Output:** [1]

**Example 4:**

**Input:** head = [1,2,3]

**Output:** [2,1,3]

### Raw Sample Test Cases
```text
[1,2,3,4]
---
[]
---
[1]
---
[1,2,3]
```

## Constraints

- The number of nodes in the list is in the range `[0, 100]`.
- - `0 <= Node.val <= 100`

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 0 ms (Beats 100.0%) |
| **Memory** | 42 MB (Beats 98.3%) |
| **Language** | Java |
| **Synced At** | 2026-12-10T04:19:57.983Z |

---

[← Back to Repository Dashboard](../../../README.md)
