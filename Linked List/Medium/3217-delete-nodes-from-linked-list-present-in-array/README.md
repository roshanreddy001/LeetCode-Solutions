# [3217. Delete Nodes From Linked List Present in Array](https://leetcode.com/problems/delete-nodes-from-linked-list-present-in-array/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Linked%20List-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Linked List |
| **Secondary Topics** | `Hashing`, `Arrays` |
| **LeetCode Tags** | `Array` · `Hash Table` · `Linked List` |
| **Solution File** | [`3217-delete-nodes-from-linked-list-present-in-array.java`](./3217-delete-nodes-from-linked-list-present-in-array.java) |

---

## Problem Description

You are given an array of integers `nums` and the `head` of a linked list. Return the `head` of the modified linked list after **removing** all nodes from the linked list that have a value that exists in `nums`.

## Examples & Test Cases

**Example 1:**

**Input:** nums = [1,2,3], head = [1,2,3,4,5]

**Output:** [4,5]

**Explanation:**

**![Problem Diagram](https://assets.leetcode.com/uploads/2024/06/11/linkedlistexample0.png)**

Remove the nodes with values 1, 2, and 3.

**Example 2:**

**Input:** nums = [1], head = [1,2,1,2,1,2]

**Output:** [2,2,2]

**Explanation:**

![Problem Diagram](https://assets.leetcode.com/uploads/2024/06/11/linkedlistexample1.png)

Remove the nodes with value 1.

**Example 3:**

**Input:** nums = [5], head = [1,2,3,4]

**Output:** [1,2,3,4]

**Explanation:**

**![Problem Diagram](https://assets.leetcode.com/uploads/2024/06/11/linkedlistexample2.png)**

No node has value 5.

### Raw Sample Test Cases
```text
[1,2,3]
[1,2,3,4,5]
---
[1]
[1,2,1,2,1,2]
---
[5]
[1,2,3,4]
```

## Constraints

- `1 <= nums.length <= 10^(5)`
- - `1 <= nums[i] <= 10^(5)`
- - All elements in `nums` are unique.
- - The number of nodes in the given list is in the range `[1, 10^(5)]`.
- - `1 <= Node.val <= 10^(5)`
- - The input is generated such that there is at least one node in the linked list that has a value not present in `nums`.

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 30 ms (Beats 5.8%) |
| **Memory** | 177.4 MB (Beats 69.3%) |
| **Language** | Java |
| **Synced At** | 2026-12-06T03:12:25.086Z |

## Hints
<details>
<summary>Hint 1</summary>

Add all elements of `nums` into a Set.

</details>

<details>
<summary>Hint 2</summary>

Scan the list to check if the current element should be deleted by checking the Set.

</details>

---

[← Back to Repository Dashboard](../../../README.md)
