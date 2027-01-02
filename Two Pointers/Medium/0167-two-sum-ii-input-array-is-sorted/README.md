# [167. Two Sum II - Input Array Is Sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Two%20Pointers-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Two Pointers |
| **Secondary Topics** | `Binary Search`, `Arrays` |
| **LeetCode Tags** | `Array` · `Two Pointers` · `Binary Search` |
| **Solution File** | [`0167-two-sum-ii-input-array-is-sorted.java`](./0167-two-sum-ii-input-array-is-sorted.java) |

---

## Problem Description

You are given a **1-indexed** array of integers `numbers` that is already **sorted in non-decreasing order**.

Find **two** numbers such that they add up to a specific `target` number. Let these two numbers be `numbers[index_(1)]` and `numbers[index_(2)]` where `1 <= index_(1) < index_(2) <= numbers.length`.

Return the indices of the two numbers `index_(1)` and `index_(2)` as an integer array `[index_(1), index_(2)]` of length 2.

The tests are generated such that there is **exactly one solution**. You **may not** use the same element twice.

Your solution must use only constant extra space.

## Examples & Test Cases

**Example 1:**

```text
Input: numbers = [2,7,11,15], target = 9
Output: [1,2]
Explanation: The sum of 2 and 7 is 9. Therefore, index1 = 1, index2 = 2. We return [1, 2].
```

**Example 2:**

```text
Input: numbers = [2,3,4], target = 6
Output: [1,3]
Explanation: The sum of 2 and 4 is 6. Therefore index1 = 1, index2 = 3. We return [1, 3].
```

**Example 3:**

```text
Input: numbers = [-1,0], target = -1
Output: [1,2]
Explanation: The sum of -1 and 0 is -1. Therefore index1 = 1, index2 = 2. We return [1, 2].
```

### Raw Sample Test Cases
```text
[2,7,11,15]
9
---
[2,3,4]
6
---
[-1,0]
-1
```

## Constraints

- `2 <= numbers.length <= 3 * 10^(4)`
- - `-1000 <= numbers[i] <= 1000`
- - `numbers` is sorted in **non-decreasing order**.
- - `-1000 <= target <= 1000`
- - The tests are generated such that there is **exactly one solution**.

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(1)` *(estimated)* |
| **Runtime** | 2 ms (Beats 98.9%) |
| **Memory** | 47.7 MB (Beats 76.7%) |
| **Language** | Java |
| **Synced At** | 2027-01-02T01:50:43.228Z |

---

[← Back to Repository Dashboard](../../../README.md)
