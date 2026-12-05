# [1669. Merge In Between Linked Lists](https://leetcode.com/problems/merge-in-between-linked-lists/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Linked%20List-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Linked List |
| **Secondary Topics** | None |
| **LeetCode Tags** | `Linked List` |
| **Solution File** | [`1669-merge-in-between-linked-lists.java`](./1669-merge-in-between-linked-lists.java) |

---

## Problem Description

You are given two linked lists: `list1` and `list2` of sizes `n` and `m` respectively.

Remove `list1`'s nodes from the `a^(th)` node to the `b^(th)` node, and put `list2` in their place.

The blue edges and nodes in the following figure indicate the result:

![Problem Diagram](https://assets.leetcode.com/uploads/2020/11/05/fig1.png)
*Build the result list and return its head.*

## Examples & Test Cases

**Example 1:**

![Problem Diagram](https://assets.leetcode.com/uploads/2024/03/01/ll.png)

```text
Input: list1 = [10,1,13,6,9,5], a = 3, b = 4, list2 = [1000000,1000001,1000002]
Output: [10,1,13,1000000,1000001,1000002,5]
Explanation: We remove the nodes 3 and 4 and put the entire list2 in their place. The blue edges and nodes in the above figure indicate the result.
```

**Example 2:**

![Problem Diagram](https://assets.leetcode.com/uploads/2020/11/05/merge_linked_list_ex2.png)

```text
Input: list1 = [0,1,2,3,4,5,6], a = 2, b = 5, list2 = [1000000,1000001,1000002,1000003,1000004]
Output: [0,1,1000000,1000001,1000002,1000003,1000004,6]
Explanation: The blue edges and nodes in the above figure indicate the result.
```

### Raw Sample Test Cases
```text
[10,1,13,6,9,5]
3
4
[1000000,1000001,1000002]
---
[0,1,2,3,4,5,6]
2
5
[1000000,1000001,1000002,1000003,1000004]
```

## Constraints

- `3 <= list1.length <= 10^(4)`
- - `1 <= a <= b < list1.length - 1`
- - `1 <= list2.length <= 10^(4)`

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 1 ms (Beats 100.0%) |
| **Memory** | 48.6 MB (Beats 85.0%) |
| **Language** | Java |
| **Synced At** | 2026-12-05T05:32:31.757Z |

## Hints
<details>
<summary>Hint 1</summary>

Check which edges need to be changed.

</details>

<details>
<summary>Hint 2</summary>

Let the next node of the (a-1)th node of list1 be the 0-th node in list 2.

</details>

<details>
<summary>Hint 3</summary>

Let the next node of the last node of list2 be the (b+1)-th node in list 1.

</details>

---

[← Back to Repository Dashboard](../../../README.md)
