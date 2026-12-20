# [946. Validate Stack Sequences](https://leetcode.com/problems/validate-stack-sequences/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Stack-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Stack |
| **Secondary Topics** | `Arrays` |
| **LeetCode Tags** | `Array` · `Stack` · `Simulation` |
| **Solution File** | [`0946-validate-stack-sequences.java`](./0946-validate-stack-sequences.java) |

---

## Problem Description

Given two integer arrays `pushed` and `popped` each with distinct values, return `true`*if this could have been the result of a sequence of push and pop operations on an initially empty stack, or*`false`*otherwise.*

## Examples & Test Cases

**Example 1:**

```text
Input: pushed = [1,2,3,4,5], popped = [4,5,3,2,1]
Output: true
Explanation: We might do the following sequence:
push(1), push(2), push(3), push(4),
pop() -> 4,
push(5),
pop() -> 5, pop() -> 3, pop() -> 2, pop() -> 1
```

**Example 2:**

```text
Input: pushed = [1,2,3,4,5], popped = [4,3,5,1,2]
Output: false
Explanation: 1 cannot be popped before 2.
```

### Raw Sample Test Cases
```text
[1,2,3,4,5]
[4,5,3,2,1]
---
[1,2,3,4,5]
[4,3,5,1,2]
```

## Constraints

- `1 <= pushed.length <= 1000`
- - `0 <= pushed[i] <= 1000`
- - All the elements of `pushed` are **unique**.
- - `popped.length == pushed.length`
- - `popped` is a permutation of `pushed`.

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n^2)` *(estimated)* |
| **Space Complexity** | `O(1)` *(estimated)* |
| **Runtime** | 2 ms (Beats 90.5%) |
| **Memory** | 46 MB (Beats 26.9%) |
| **Language** | Java |
| **Synced At** | 2026-12-20T06:04:50.101Z |

---

[← Back to Repository Dashboard](../../../README.md)
