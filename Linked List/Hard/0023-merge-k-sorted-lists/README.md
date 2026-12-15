# [23. Merge k Sorted Lists](https://leetcode.com/problems/merge-k-sorted-lists/)

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-ef4444?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Linked%20List-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Hard |
| **Primary Topic** | Linked List |
| **Secondary Topics** | `Heap / Priority Queue`, `Sorting`, `Recursion` |
| **LeetCode Tags** | `Linked List` · `Divide and Conquer` · `Heap (Priority Queue)` · `Merge Sort` · `Tournament Sort` |
| **Solution File** | [`0023-merge-k-sorted-lists.java`](./0023-merge-k-sorted-lists.java) |

---

## Problem Description

You are given an array of `k` linked-lists `lists`, each linked-list is sorted in ascending order.

*Merge all the linked-lists into one sorted linked-list and return it.*

## Examples & Test Cases

**Example 1:**

```text
Input: lists = [[1,4,5],[1,3,4],[2,6]]
Output: [1,1,2,3,4,4,5,6]
Explanation: The linked-lists are:
[
  1->4->5,
  1->3->4,
  2->6
]
merging them into one sorted linked list:
1->1->2->3->4->4->5->6
```

**Example 2:**

```text
Input: lists = []
Output: []
```

**Example 3:**

```text
Input: lists = [[]]
Output: []
```

### Raw Sample Test Cases
```text
[[1,4,5],[1,3,4],[2,6]]
---
[]
---
[[]]
```

## Constraints

- `k == lists.length`
- - `0 <= k <= 10^(4)`
- - `0 <= lists[i].length <= 500`
- - `-10^(4) <= lists[i][j] <= 10^(4)`
- - `lists[i]` is sorted in **ascending order**.
- - The sum of `lists[i].length` will not exceed `10^(4)`.

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n^2)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 9 ms (Beats 18.7%) |
| **Memory** | 45.7 MB (Beats 96.2%) |
| **Language** | Java |
| **Synced At** | 2026-12-15T11:30:09.243Z |

---

[← Back to Repository Dashboard](../../../README.md)
