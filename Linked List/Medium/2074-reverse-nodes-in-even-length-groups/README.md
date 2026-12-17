# [2074. Reverse Nodes in Even Length Groups](https://leetcode.com/problems/reverse-nodes-in-even-length-groups/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Linked%20List-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Linked List |
| **Secondary Topics** | None |
| **LeetCode Tags** | `Linked List` |
| **Solution File** | [`2074-reverse-nodes-in-even-length-groups.java`](./2074-reverse-nodes-in-even-length-groups.java) |

---

## Problem Description

You are given the `head` of a linked list.

The nodes in the linked list are **sequentially** assigned to **non-empty** groups whose lengths form the sequence of the natural numbers (`1, 2, 3, 4, ...`). The **length** of a group is the number of nodes assigned to it. In other words,

	- The `1^(st)` node is assigned to the first group.

	- The `2^(nd)` and the `3^(rd)` nodes are assigned to the second group.

	- The `4^(th)`, `5^(th)`, and `6^(th)` nodes are assigned to the third group, and so on.

Note that the length of the last group may be less than or equal to `1 + the length of the second to last group`.

**Reverse** the nodes in each group with an **even** length, and return *the* `head` *of the modified linked list*.

## Examples & Test Cases

**Example 1:**

![Problem Diagram](https://assets.leetcode.com/uploads/2021/10/25/eg1.png)

```text
Input: head = [5,2,6,3,9,1,7,3,8,4]
Output: [5,6,2,3,9,1,4,8,3,7]
Explanation:
- The length of the first group is 1, which is odd, hence no reversal occurs.
- The length of the second group is 2, which is even, hence the nodes are reversed.
- The length of the third group is 3, which is odd, hence no reversal occurs.
- The length of the last group is 4, which is even, hence the nodes are reversed.
```

**Example 2:**

![Problem Diagram](https://assets.leetcode.com/uploads/2021/10/25/eg2.png)

```text
Input: head = [1,1,0,6]
Output: [1,0,1,6]
Explanation:
- The length of the first group is 1. No reversal occurs.
- The length of the second group is 2. The nodes are reversed.
- The length of the last group is 1. No reversal occurs.
```

**Example 3:**

![Problem Diagram](https://assets.leetcode.com/uploads/2021/11/17/ex3.png)

```text
Input: head = [1,1,0,6,5]
Output: [1,0,1,5,6]
Explanation:
- The length of the first group is 1. No reversal occurs.
- The length of the second group is 2. The nodes are reversed.
- The length of the last group is 2. The nodes are reversed.
```

### Raw Sample Test Cases
```text
[5,2,6,3,9,1,7,3,8,4]
---
[1,1,0,6]
---
[1,1,0,6,5]
```

## Constraints

- The number of nodes in the list is in the range `[1, 10^(5)]`.
- - `0 <= Node.val <= 10^(5)`

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n^2)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 5 ms (Beats 96.8%) |
| **Memory** | 197 MB (Beats 67.6%) |
| **Language** | Java |
| **Synced At** | 2026-12-17T05:08:08.516Z |

## Hints
<details>
<summary>Hint 1</summary>

Consider the list structure ...A → (B → ... → C) → D..., where the nodes between B and C (inclusive) form a group, A is the last node of the previous group, and D is the first node of the next group. How can you utilize this structure?

</details>

<details>
<summary>Hint 2</summary>

Suppose you have B → ... → C reversed (because it was of even length) so that it is now C → ... → B. What references do you need to fix so that the transitions between the previous, current, and next groups are correct?

</details>

<details>
<summary>Hint 3</summary>

A.next should be set to C, and B.next should be set to D.

</details>

<details>
<summary>Hint 4</summary>

Once the current group is finished being modified, you need to find the new A, B, C, and D nodes for the next group. How can you use the old A, B, C, and D nodes to find the new ones?

</details>

<details>
<summary>Hint 5</summary>

The new A is either the old B or old C depending on if the group was of even or odd length. The new B is always the old D. The new C and D can be found based on the new B and the next group's length.

</details>

<details>
<summary>Hint 6</summary>

You can set the initial values of A, B, C, and D to A = null, B = head, C = head, D = head.next. Repeat the steps from the previous hints until D is null.

</details>

---

[← Back to Repository Dashboard](../../../README.md)
