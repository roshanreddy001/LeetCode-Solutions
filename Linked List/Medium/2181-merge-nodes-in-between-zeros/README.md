# [2181. Merge Nodes in Between Zeros](https://leetcode.com/problems/merge-nodes-in-between-zeros/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Linked%20List-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Linked List |
| **Secondary Topics** | `Arrays` |
| **LeetCode Tags** | `Linked List` · `Simulation` |
| **Solution File** | [`2181-merge-nodes-in-between-zeros.java`](./2181-merge-nodes-in-between-zeros.java) |

---

## Problem Description

You are given the `head` of a linked list, which contains a series of integers **separated** by `0`'s. The **beginning** and **end** of the linked list will have `Node.val == 0`.

For **every**two consecutive `0`'s, **merge** all the nodes lying in between them into a single node whose value is the **sum** of all the merged nodes. The modified list should not contain any `0`'s.

Return *the* `head` *of the modified linked list*.

## Examples & Test Cases

**Example 1:**

![Problem Diagram](https://assets.leetcode.com/uploads/2022/02/02/ex1-1.png)

```text
Input: head = [0,3,1,0,4,5,2,0]
Output: [4,11]
Explanation: 
The above figure represents the given linked list. The modified list contains
- The sum of the nodes marked in green: 3 + 1 = 4.
- The sum of the nodes marked in red: 4 + 5 + 2 = 11.
```

**Example 2:**

![Problem Diagram](https://assets.leetcode.com/uploads/2022/02/02/ex2-1.png)

```text
Input: head = [0,1,0,3,0,2,2,0]
Output: [1,3,4]
Explanation: 
The above figure represents the given linked list. The modified list contains
- The sum of the nodes marked in green: 1 = 1.
- The sum of the nodes marked in red: 3 = 3.
- The sum of the nodes marked in yellow: 2 + 2 = 4.
```

### Raw Sample Test Cases
```text
[0,3,1,0,4,5,2,0]
---
[0,1,0,3,0,2,2,0]
```

## Constraints

- The number of nodes in the list is in the range `[3, 2 * 10^(5)]`.
- - `0 <= Node.val <= 1000`
- - There are **no** two consecutive nodes with `Node.val == 0`.
- - The **beginning** and **end** of the linked list have `Node.val == 0`.

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n^2)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 4 ms (Beats 100.0%) |
| **Memory** | 224.6 MB (Beats 93.1%) |
| **Language** | Java |
| **Synced At** | 2026-12-05T10:07:17.096Z |

## Hints
<details>
<summary>Hint 1</summary>

How can you use two pointers to modify the original list into the new list?

</details>

<details>
<summary>Hint 2</summary>

Have a pointer traverse the entire linked list, while another pointer looks at a node that is currently being modified.

</details>

<details>
<summary>Hint 3</summary>

Keep on summing the values of the nodes between the traversal pointer and the modifying pointer until the former comes across a ‘0’. In that case, the modifying pointer is incremented to modify the next node.

</details>

<details>
<summary>Hint 4</summary>

Do not forget to have the next pointer of the final node of the modified list point to null.

</details>

---

[← Back to Repository Dashboard](../../../README.md)
