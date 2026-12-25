# [148. Sort List](https://leetcode.com/problems/sort-list/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Linked%20List-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Linked List |
| **Secondary Topics** | `Two Pointers`, `Sorting`, `Recursion` |
| **LeetCode Tags** | `Linked List` · `Two Pointers` · `Divide and Conquer` · `Sorting` · `Merge Sort` |
| **Solution File** | [`0148-sort-list.java`](./0148-sort-list.java) |

---

## Problem Description

Given the `head` of a linked list, return *the list after sorting it in **ascending order***.

## Examples & Test Cases

**Example 1:**

![Problem Diagram](https://assets.leetcode.com/uploads/2020/09/14/sort_list_1.jpg)

```text
Input: head = [4,2,1,3]
Output: [1,2,3,4]
```

**Example 2:**

![Problem Diagram](https://assets.leetcode.com/uploads/2020/09/14/sort_list_2.jpg)

```text
Input: head = [-1,5,3,4,0]
Output: [-1,0,3,4,5]
```

**Example 3:**

```text
Input: head = []
Output: []
```

### Raw Sample Test Cases
```text
[4,2,1,3]
---
[-1,5,3,4,0]
---
[]
```

## Constraints

- The number of nodes in the list is in the range `[0, 5 * 10^(4)]`.
- - `-10^(5) <= Node.val <= 10^(5)`

**Follow up:** Can you sort the linked list in `O(n logn)` time and `O(1)` memory (i.e. constant space)?

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n^2)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 1789 ms |
| **Memory** | 61.6 MB |
| **Language** | Java |
| **Synced At** | 2026-12-25T15:26:11.869Z |

---

[← Back to Repository Dashboard](../../../README.md)
