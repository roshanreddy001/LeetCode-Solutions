# [26. Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-22c55e?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Two%20Pointers-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Easy |
| **Primary Topic** | Two Pointers |
| **Secondary Topics** | `Arrays` |
| **LeetCode Tags** | `Array` · `Two Pointers` |
| **Solution File** | [`0026-remove-duplicates-from-sorted-array.java`](./0026-remove-duplicates-from-sorted-array.java) |

---

## Problem Description

You are given an integer array `nums` sorted in **non-decreasing order**. Let `k` be the number of distinct elements in `nums`.

Your task is to:

	- Modify `nums` **in-place** so that its first `k` elements contain each distinct value exactly once, in sorted order.

	- Return `k`.

Only the first `k` elements of `nums` are checked. The remaining elements can have any value, and you do not need to change the length of the array.

**Custom Judge:**

The judge will test your solution with the following code:

```text
int[] nums = [...]; // Input array
int[] expectedNums = [...]; // The expected answer with correct length

int k = removeDuplicates(nums); // Calls your implementation

assert k == expectedNums.length;
for (int i = 0; i < k; i++) {
    assert nums[i] == expectedNums[i];
}
```

If all assertions pass, then your solution will be **accepted**.

## Examples & Test Cases

**Example 1:**

```text
Input: nums = [1,1,2]
Output: 2, nums = [1,2,_]
Explanation: Your function should return k = 2, with the first two elements of nums being 1 and 2 respectively.
It does not matter what you leave beyond the returned k (hence they are underscores).
```

**Example 2:**

```text
Input: nums = [0,0,1,1,1,2,2,3,3,4]
Output: 5, nums = [0,1,2,3,4,_,_,_,_,_]
Explanation: Your function should return k = 5, with the first five elements of nums being 0, 1, 2, 3, and 4 respectively.
It does not matter what you leave beyond the returned k (hence they are underscores).
```

### Raw Sample Test Cases
```text
[1,1,2]
---
[0,0,1,1,1,2,2,3,3,4]
```

## Constraints

- `1 <= nums.length <= 3 * 10^(4)`
- - `-100 <= nums[i] <= 100`
- - `nums` is sorted in **non-decreasing** order.

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(1)` *(estimated)* |
| **Runtime** | 1 ms (Beats 98.7%) |
| **Memory** | 46 MB (Beats 77.7%) |
| **Language** | Java |
| **Synced At** | 2026-12-11T17:52:36.983Z |

## Hints
<details>
<summary>Hint 1</summary>

In this problem, the key point to focus on is the input array being sorted. As far as duplicate elements are concerned, what is their positioning in the array when the given array is sorted? Look at the image below for the answer. If we know the position of one of the elements, do we also know the positioning of all the duplicate elements?

![Problem Diagram](https://assets.leetcode.com/uploads/2019/10/20/hint_rem_dup.png)

</details>

<details>
<summary>Hint 2</summary>

We need to modify the array in-place and the size of the final array would potentially be smaller than the size of the input array. So, we ought to use a two-pointer approach here. One, that would keep track of the current element in the original array and another one for just the unique elements.

</details>

<details>
<summary>Hint 3</summary>

Essentially, once an element is encountered, you simply need to **bypass** its duplicates and move on to the next unique element.

</details>

---

[← Back to Repository Dashboard](../../../README.md)
