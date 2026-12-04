# [2807. Insert Greatest Common Divisors in Linked List](https://leetcode.com/problems/insert-greatest-common-divisors-in-linked-list/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Linked%20List-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Linked List |
| **Secondary Topics** | `Math and Number Theory` |
| **LeetCode Tags** | `Linked List` · `Math` · `Number Theory` |
| **Solution File** | [`2807-insert-greatest-common-divisors-in-linked-list.java`](./2807-insert-greatest-common-divisors-in-linked-list.java) |

---

## Problem Description

Given the head of a linked list `head`, in which each node contains an integer value.

Between every pair of adjacent nodes, insert a new node with a value equal to the **greatest common divisor** of them.

Return *the linked list after insertion*.

The **greatest common divisor** of two numbers is the largest positive integer that evenly divides both numbers.

## Examples & Test Cases

**Example 1:**

![Problem Diagram](https://assets.leetcode.com/uploads/2023/07/18/ex1_copy.png)

```text
Input: head = [18,6,10,3]
Output: [18,6,6,2,10,1,3]
Explanation: The 1st diagram denotes the initial linked list and the 2nd diagram denotes the linked list after inserting the new nodes (nodes in blue are the inserted nodes).
- We insert the greatest common divisor of 18 and 6 = 6 between the 1st and the 2nd nodes.
- We insert the greatest common divisor of 6 and 10 = 2 between the 2nd and the 3rd nodes.
- We insert the greatest common divisor of 10 and 3 = 1 between the 3rd and the 4th nodes.
There are no more adjacent nodes, so we return the linked list.
```

**Example 2:**

![Problem Diagram](https://assets.leetcode.com/uploads/2023/07/18/ex2_copy1.png)

```text
Input: head = [7]
Output: [7]
Explanation: The 1st diagram denotes the initial linked list and the 2nd diagram denotes the linked list after inserting the new nodes.
There are no pairs of adjacent nodes, so we return the initial linked list.
```

### Raw Sample Test Cases
```text
[18,6,10,3]
---
[7]
```

## Constraints

- The number of nodes in the list is in the range `[1, 5000]`.
- - `1 <= Node.val <= 1000`

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 2 ms (Beats 89.0%) |
| **Memory** | 46.9 MB (Beats 31.9%) |
| **Language** | Java |
| **Synced At** | 2026-12-04T13:50:54.431Z |

---

[← Back to Repository Dashboard](../../../README.md)
