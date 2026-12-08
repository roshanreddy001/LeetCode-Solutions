# [141. Linked List Cycle](https://leetcode.com/problems/linked-list-cycle/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-22c55e?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Linked%20List-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Easy |
| **Primary Topic** | Linked List |
| **Secondary Topics** | `Two Pointers`, `Hashing` |
| **LeetCode Tags** | `Hash Table` · `Linked List` · `Two Pointers` · `Floyd's Cycle Finding Algorithm` |
| **Solution File** | [`0141-linked-list-cycle.java`](./0141-linked-list-cycle.java) |

---

## Problem Description

Given `head`, the head of a linked list, determine if the linked list has a cycle in it.

There is a cycle in a linked list if there is some node in the list that can be reached again by continuously following the `next` pointer. Internally, `pos` is used to denote the index of the node that tail's `next` pointer is connected to. **Note that `pos` is not passed as a parameter**.

Return `true`*if there is a cycle in the linked list*. Otherwise, return `false`.

## Examples & Test Cases

**Example 1:**

![Problem Diagram](https://assets.leetcode.com/uploads/2018/12/07/circularlinkedlist.png)

```text
Input: head = [3,2,0,-4], pos = 1
Output: true
Explanation: There is a cycle in the linked list, where the tail connects to the 1st node (0-indexed).
```

**Example 2:**

![Problem Diagram](https://assets.leetcode.com/uploads/2018/12/07/circularlinkedlist_test2.png)

```text
Input: head = [1,2], pos = 0
Output: true
Explanation: There is a cycle in the linked list, where the tail connects to the 0th node.
```

**Example 3:**

![Problem Diagram](https://assets.leetcode.com/uploads/2018/12/07/circularlinkedlist_test3.png)

```text
Input: head = [1], pos = -1
Output: false
Explanation: There is no cycle in the linked list.
```

### Raw Sample Test Cases
```text
[3,2,0,-4]
1
---
[1,2]
0
---
[1]
-1
```

## Constraints

- The number of the nodes in the list is in the range `[0, 10^(4)]`.
- - `-10^(5) <= Node.val <= 10^(5)`
- - `pos` is `-1` or a **valid index** in the linked-list.

**Follow up:** Can you solve it using `O(1)` (i.e. constant) memory?

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(1)` *(estimated)* |
| **Runtime** | 0 ms (Beats 100.0%) |
| **Memory** | 46.2 MB (Beats 75.7%) |
| **Language** | Java |
| **Synced At** | 2026-12-08T10:57:40.004Z |

---

[← Back to Repository Dashboard](../../../README.md)
