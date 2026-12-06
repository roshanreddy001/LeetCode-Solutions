# [153. Find Minimum in Rotated Sorted Array](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Binary%20Search-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Binary Search |
| **Secondary Topics** | `Arrays` |
| **LeetCode Tags** | `Array` · `Binary Search` |
| **Solution File** | [`0153-find-minimum-in-rotated-sorted-array.java`](./0153-find-minimum-in-rotated-sorted-array.java) |

---

## Problem Description

Suppose an array of length `n` sorted in ascending order is **rotated** between `1` and `n` times. For example, the array `nums = [0,1,2,4,5,6,7]` might become:

	- `[4,5,6,7,0,1,2]` if it was rotated `4` times.

	- `[0,1,2,4,5,6,7]` if it was rotated `7` times.

Notice that **rotating** an array `[a[0], a[1], a[2], ..., a[n-1]]` 1 time results in the array `[a[n-1], a[0], a[1], a[2], ..., a[n-2]]`.

Given the sorted rotated array `nums` of **unique** elements, return *the minimum element of this array*.

You must write an algorithm that runs in `O(log n) time`.

## Examples & Test Cases

**Example 1:**

```text
Input: nums = [3,4,5,1,2]
Output: 1
Explanation: The original array was [1,2,3,4,5] rotated 3 times.
```

**Example 2:**

```text
Input: nums = [4,5,6,7,0,1,2]
Output: 0
Explanation: The original array was [0,1,2,4,5,6,7] and it was rotated 4 times.
```

**Example 3:**

```text
Input: nums = [11,13,15,17]
Output: 11
Explanation: The original array was [11,13,15,17] and it was rotated 4 times.
```

### Raw Sample Test Cases
```text
[3,4,5,1,2]
---
[4,5,6,7,0,1,2]
---
[11,13,15,17]
```

## Constraints

- `n == nums.length`
- - `1 <= n <= 5000`
- - `-5000 <= nums[i] <= 5000`
- - All the integers of `nums` are **unique**.
- - `nums` is sorted and rotated between `1` and `n` times.

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(log n)` *(estimated)* |
| **Space Complexity** | `O(1)` *(estimated)* |
| **Runtime** | 0 ms |
| **Memory** | 42.4 MB |
| **Language** | Java |
| **Synced At** | 2026-12-06T06:29:05.838Z |

## Hints
<details>
<summary>Hint 1</summary>

Array was originally in ascending order. Now that the array is rotated, there would be a point in the array where there is a small deflection from the increasing sequence. eg. The array would be something like [4, 5, 6, 7, 0, 1, 2].

</details>

<details>
<summary>Hint 2</summary>

You can divide the search space into two and see which direction to go.
Can you think of an algorithm which has O(logN) search complexity?

</details>

<details>
<summary>Hint 3</summary>

- All the elements to the left of inflection point > first element of the array.

- All the elements to the right of inflection point < first element of the array.

</details>

---

[← Back to Repository Dashboard](../../../README.md)
