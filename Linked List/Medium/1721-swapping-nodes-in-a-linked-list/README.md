# [1721. Swapping Nodes in a Linked List](https://leetcode.com/problems/swapping-nodes-in-a-linked-list/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Linked%20List-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Linked List |
| **Secondary Topics** | `Two Pointers` |
| **LeetCode Tags** | `Linked List` · `Two Pointers` |
| **Solution File** | [`1721-swapping-nodes-in-a-linked-list.java`](./1721-swapping-nodes-in-a-linked-list.java) |

---

## Problem Description

You are given the `head` of a linked list, and an integer `k`.

Return *the head of the linked list after **swapping** the values of the*`k^(th)` *node from the beginning and the*`k^(th)` *node from the end (the list is **1-indexed**).*

## Examples & Test Cases

**Example 1:**

![Problem Diagram](https://assets.leetcode.com/uploads/2020/09/21/linked1.jpg)

```text
Input: head = [1,2,3,4,5], k = 2
Output: [1,4,3,2,5]
```

**Example 2:**

```text
Input: head = [7,9,6,6,7,8,3,0,9,5], k = 5
Output: [7,9,6,6,8,7,3,0,9,5]
```

### Raw Sample Test Cases
```text
[1,2,3,4,5]
2
---
[7,9,6,6,7,8,3,0,9,5]
5
```

## Constraints

- The number of nodes in the list is `n`.
- - `1 <= k <= n <= 10^(5)`
- - `0 <= Node.val <= 100`

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 2 ms (Beats 66.9%) |
| **Memory** | 117.5 MB (Beats 98.0%) |
| **Language** | Java |
| **Synced At** | 2026-12-10T11:22:14.746Z |

## Hints
<details>
<summary>Hint 1</summary>

We can traverse the linked list and store the elements in an array.

</details>

<details>
<summary>Hint 2</summary>

Upon conversion to an array, we can swap the required elements by indexing the array.

</details>

<details>
<summary>Hint 3</summary>

We can rebuild the linked list using the order of the elements in the array.

</details>

---

[← Back to Repository Dashboard](../../../README.md)
