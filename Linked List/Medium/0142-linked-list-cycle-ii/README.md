# [142. Linked List Cycle II](https://leetcode.com/problems/linked-list-cycle-ii/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Linked%20List-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Linked List |
| **Secondary Topics** | `Two Pointers`, `Hashing` |
| **LeetCode Tags** | `Hash Table` · `Linked List` · `Two Pointers` · `Floyd's Cycle Finding Algorithm` |
| **Solution File** | [`0142-linked-list-cycle-ii.java`](./0142-linked-list-cycle-ii.java) |

---

## Problem Description

Given the `head` of a linked list, return *the node where the cycle begins. If there is no cycle, return*`null`.

There is a cycle in a linked list if there is some node in the list that can be reached again by continuously following the `next` pointer. Internally, `pos` is used to denote the index of the node that tail's `next` pointer is connected to (**0-indexed**). It is `-1` if there is no cycle. **Note that** `pos` **is not passed as a parameter**.

**Do not modify** the linked list.

## Examples & Test Cases

**Example 1:**

![Problem Diagram](https://assets.leetcode.com/uploads/2018/12/07/circularlinkedlist.png)

```text
Input: head = [3,2,0,-4], pos = 1
Output: tail connects to node index 1
Explanation: There is a cycle in the linked list, where tail connects to the second node.
```

**Example 2:**

![Problem Diagram](https://assets.leetcode.com/uploads/2018/12/07/circularlinkedlist_test2.png)

```text
Input: head = [1,2], pos = 0
Output: tail connects to node index 0
Explanation: There is a cycle in the linked list, where tail connects to the first node.
```

**Example 3:**

![Problem Diagram](https://assets.leetcode.com/uploads/2018/12/07/circularlinkedlist_test3.png)

```text
Input: head = [1], pos = -1
Output: no cycle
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
| **Time Complexity** | `O(n^2)` *(estimated)* |
| **Space Complexity** | `O(1)` *(estimated)* |
| **Runtime** | 1 ms (Beats 25.0%) |
| **Memory** | 45.5 MB (Beats 98.6%) |
| **Language** | Java |
| **Synced At** | 2026-12-08T11:47:48.821Z |

---

[← Back to Repository Dashboard](../../../README.md)
