# [19. Remove Nth Node From End of List](https://leetcode.com/problems/remove-nth-node-from-end-of-list/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Linked%20List-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Linked List |
| **Secondary Topics** | `Two Pointers` |
| **LeetCode Tags** | `Linked List` · `Two Pointers` |
| **Solution File** | [`0019-remove-nth-node-from-end-of-list.java`](./0019-remove-nth-node-from-end-of-list.java) |

---

## Problem Description

Given the `head` of a linked list, remove the `n^(th)` node from the end of the list and return its head.

## Examples & Test Cases

**Example 1:**

![Problem Diagram](https://assets.leetcode.com/uploads/2020/10/03/remove_ex1.jpg)

```text
Input: head = [1,2,3,4,5], n = 2
Output: [1,2,3,5]
```

**Example 2:**

```text
Input: head = [1], n = 1
Output: []
```

**Example 3:**

```text
Input: head = [1,2], n = 1
Output: [1]
```

### Raw Sample Test Cases
```text
[1,2,3,4,5]
2
---
[1]
1
---
[1,2]
1
```

## Constraints

- The number of nodes in the list is `sz`.
- - `1 <= sz <= 30`
- - `0 <= Node.val <= 100`
- - `1 <= n <= sz`

**Follow up:** Could you do this in one pass?

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 0 ms (Beats 100.0%) |
| **Memory** | 43 MB (Beats 62.2%) |
| **Language** | Java |
| **Synced At** | 2026-12-07T16:44:43.987Z |

## Hints
<details>
<summary>Hint 1</summary>

Maintain two pointers and update one with a delay of n steps.

</details>

---

[← Back to Repository Dashboard](../../../README.md)
