# [2816. Double a Number Represented as a Linked List](https://leetcode.com/problems/double-a-number-represented-as-a-linked-list/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Linked%20List-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Linked List |
| **Secondary Topics** | `Stack`, `Math and Number Theory` |
| **LeetCode Tags** | `Linked List` · `Math` · `Stack` |
| **Solution File** | [`2816-double-a-number-represented-as-a-linked-list.java`](./2816-double-a-number-represented-as-a-linked-list.java) |

---

## Problem Description

You are given the `head` of a **non-empty** linked list representing a non-negative integer without leading zeroes.

Return *the*`head`*of the linked list after **doubling** it*.

## Examples & Test Cases

**Example 1:**

![Problem Diagram](https://assets.leetcode.com/uploads/2023/05/28/example.png)

```text
Input: head = [1,8,9]
Output: [3,7,8]
Explanation: The figure above corresponds to the given linked list which represents the number 189. Hence, the returned linked list represents the number 189 * 2 = 378.
```

**Example 2:**

![Problem Diagram](https://assets.leetcode.com/uploads/2023/05/28/example2.png)

```text
Input: head = [9,9,9]
Output: [1,9,9,8]
Explanation: The figure above corresponds to the given linked list which represents the number 999. Hence, the returned linked list reprersents the number 999 * 2 = 1998.
```

### Raw Sample Test Cases
```text
[1,8,9]
---
[9,9,9]
```

## Constraints

- The number of nodes in the list is in the range `[1, 10^(4)]`
- - `0
- - The input is generated such that the list represents a number that does not have leading zeros, except the number `0` itself.

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 5 ms (Beats 78.8%) |
| **Memory** | 48.1 MB (Beats 22.1%) |
| **Language** | Java |
| **Synced At** | 2026-12-18T11:21:37.739Z |

## Hints
<details>
<summary>Hint 1</summary>

Traverse the linked list from the least significant digit to the most significant digit and multiply each node's value by 2

</details>

<details>
<summary>Hint 2</summary>

Handle any carry-over digits that may arise during the doubling process.

</details>

<details>
<summary>Hint 3</summary>

If there is a carry-over digit on the most significant digit, create a new node with that value and point it to the start of the given linked list and return it.

</details>

---

[← Back to Repository Dashboard](../../../README.md)
