# [92. Reverse Linked List II](https://leetcode.com/problems/reverse-linked-list-ii/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Linked%20List-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Linked List |
| **Secondary Topics** | None |
| **LeetCode Tags** | `Linked List` |
| **Solution File** | [`0092-reverse-linked-list-ii.java`](./0092-reverse-linked-list-ii.java) |

---

## Problem Description

Given the `head` of a singly linked list and two integers `left` and `right` where `left <= right`, reverse the nodes of the list from position `left` to position `right`, and return *the reversed list*.

## Examples & Test Cases

**Example 1:**

![Problem Diagram](https://assets.leetcode.com/uploads/2021/02/19/rev2ex2.jpg)

```text
Input: head = [1,2,3,4,5], left = 2, right = 4
Output: [1,4,3,2,5]
```

**Example 2:**

```text
Input: head = [5], left = 1, right = 1
Output: [5]
```

### Raw Sample Test Cases
```text
[1,2,3,4,5]
2
4
---
[5]
1
1
```

## Constraints

- The number of nodes in the list is `n`.
- - `1 <= n <= 500`
- - `-500 <= Node.val <= 500`
- - `1 <= left <= right <= n`

**Follow up:** Could you do it in one pass?

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 6 ms (Beats 0.4%) |
| **Memory** | 42.5 MB (Beats 42.5%) |
| **Language** | Java |
| **Synced At** | 2026-12-15T05:53:26.942Z |

---

[← Back to Repository Dashboard](../../../README.md)
