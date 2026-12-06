# [88. Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-22c55e?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Two%20Pointers-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Easy |
| **Primary Topic** | Two Pointers |
| **Secondary Topics** | `Sorting`, `Arrays` |
| **LeetCode Tags** | `Array` · `Two Pointers` · `Sorting` |
| **Solution File** | [`0088-merge-sorted-array.java`](./0088-merge-sorted-array.java) |

---

## Problem Description

You are given two integer arrays `nums1` and `nums2`, sorted in **non-decreasing order**, and two integers `m` and `n`, representing the number of elements in `nums1` and `nums2` respectively.

**Merge** `nums1` and `nums2` into a single array sorted in **non-decreasing order**.

The final sorted array should not be returned by the function, but instead be *stored inside the array*`nums1`. To accommodate this, `nums1` has a length of `m + n`, where the first `m` elements denote the elements that should be merged, and the last `n` elements are set to `0` and should be ignored. `nums2` has a length of `n`.

## Examples & Test Cases

**Example 1:**

```text
Input: nums1 = [1,2,3,0,0,0], m = 3, nums2 = [2,5,6], n = 3
Output: [1,2,2,3,5,6]
Explanation: The arrays we are merging are [1,2,3] and [2,5,6].
The result of the merge is [1,2,2,3,5,6] with the underlined elements coming from nums1.
```

**Example 2:**

```text
Input: nums1 = [1], m = 1, nums2 = [], n = 0
Output: [1]
Explanation: The arrays we are merging are [1] and [].
The result of the merge is [1].
```

**Example 3:**

```text
Input: nums1 = [0], m = 0, nums2 = [1], n = 1
Output: [1]
Explanation: The arrays we are merging are [] and [1].
The result of the merge is [1].
Note that because m = 0, there are no elements in nums1. The 0 is only there to ensure the merge result can fit in nums1.
```

### Raw Sample Test Cases
```text
[1,2,3,0,0,0]
3
[2,5,6]
3
---
[1]
1
[]
0
---
[0]
0
[1]
1
```

## Constraints

- `nums1.length == m + n`
- - `nums2.length == n`
- - `0 <= m, n <= 200`
- - `1 <= m + n <= 200`
- - `-10^(9) <= nums1[i], nums2[j] <= 10^(9)`

**Follow up:**Can you come up with an algorithm that runs in `O(m + n)` time?

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(1)` *(estimated)* |
| **Runtime** | 0 ms |
| **Memory** | 43.9 MB |
| **Language** | Java |
| **Synced At** | 2026-12-06T06:28:44.035Z |

## Hints
<details>
<summary>Hint 1</summary>

You can easily solve this problem if you simply think about two elements at a time rather than two arrays. We know that each of the individual arrays is sorted. What we don't know is how they will intertwine. Can we take a local decision and arrive at an optimal solution?

</details>

<details>
<summary>Hint 2</summary>

If you simply consider one element each at a time from the two arrays and make a decision and proceed accordingly, you will arrive at the optimal solution.

</details>

---

[← Back to Repository Dashboard](../../../README.md)
