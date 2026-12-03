# [1290. Convert Binary Number in a Linked List to Integer](https://leetcode.com/problems/convert-binary-number-in-a-linked-list-to-integer/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-22c55e?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Linked%20List-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Easy |
| **Primary Topic** | Linked List |
| **Secondary Topics** | `Math and Number Theory` |
| **LeetCode Tags** | `Linked List` · `Math` |
| **Solution File** | [`1290-convert-binary-number-in-a-linked-list-to-integer.java`](./1290-convert-binary-number-in-a-linked-list-to-integer.java) |

---

## Problem Description

Given `head` which is a reference node to a singly-linked list. The value of each node in the linked list is either `0` or `1`. The linked list holds the binary representation of a number.

Return the *decimal value* of the number in the linked list.

The **most significant bit** is at the head of the linked list.

## Examples & Test Cases

**Example 1:**

![Problem Diagram](https://assets.leetcode.com/uploads/2019/12/05/graph-1.png)

```text
Input: head = [1,0,1]
Output: 5
Explanation: (101) in base 2 = (5) in base 10
```

**Example 2:**

```text
Input: head = [0]
Output: 0
```

### Raw Sample Test Cases
```text
[1,0,1]
---
[0]
```

## Constraints

- The Linked List is not empty.
- - Number of nodes will not exceed `30`.
- - Each node's value is either `0` or `1`.

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 0 ms (Beats 100.0%) |
| **Memory** | 42.4 MB (Beats 47.9%) |
| **Language** | Java |
| **Synced At** | 2026-12-03T10:32:46.173Z |

## Hints
<details>
<summary>Hint 1</summary>

Traverse the linked list and store all values in a string or array. convert the values obtained to decimal value.

</details>

<details>
<summary>Hint 2</summary>

You can solve the problem in O(1) memory using bits operation. use shift left operation ( << ) and or operation ( | ) to get the decimal value in one operation.

</details>

---

[← Back to Repository Dashboard](../../../README.md)
