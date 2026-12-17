# [147. Insertion Sort List](https://leetcode.com/problems/insertion-sort-list/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Linked%20List-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Linked List |
| **Secondary Topics** | `Sorting` |
| **LeetCode Tags** | `Linked List` · `Sorting` |
| **Solution File** | [`0147-insertion-sort-list.java`](./0147-insertion-sort-list.java) |

---

## Problem Description

Given the `head` of a singly linked list, sort the list using **insertion sort**, and return *the sorted list's head*.

The steps of the **insertion sort** algorithm:

	- Insertion sort iterates, consuming one input element each repetition and growing a sorted output list.

	- At each iteration, insertion sort removes one element from the input data, finds the location it belongs within the sorted list and inserts it there.

	- It repeats until no input elements remain.

The following is a graphical example of the insertion sort algorithm. The partially sorted list (black) initially contains only the first element in the list. One element (red) is removed from the input data and inserted in-place into the sorted list with each iteration.

![Problem Diagram](https://upload.wikimedia.org/wikipedia/commons/0/0f/Insertion-sort-example-300px.gif)

## Examples & Test Cases

**Example 1:**

![Problem Diagram](https://assets.leetcode.com/uploads/2021/03/04/sort1linked-list.jpg)

```text
Input: head = [4,2,1,3]
Output: [1,2,3,4]
```

**Example 2:**

![Problem Diagram](https://assets.leetcode.com/uploads/2021/03/04/sort2linked-list.jpg)

```text
Input: head = [-1,5,3,4,0]
Output: [-1,0,3,4,5]
```

### Raw Sample Test Cases
```text
[4,2,1,3]
---
[-1,5,3,4,0]
```

## Constraints

- The number of nodes in the list is in the range `[1, 5000]`.
- - `-5000 <= Node.val <= 5000`

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n^2)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 3 ms (Beats 98.2%) |
| **Memory** | 45.7 MB (Beats 79.9%) |
| **Language** | Java |
| **Synced At** | 2026-12-17T07:20:56.798Z |

---

[← Back to Repository Dashboard](../../../README.md)
