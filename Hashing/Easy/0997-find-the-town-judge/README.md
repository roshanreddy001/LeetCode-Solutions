# [997. Find the Town Judge](https://leetcode.com/problems/find-the-town-judge/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-22c55e?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Hashing-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Easy |
| **Primary Topic** | Hashing |
| **Secondary Topics** | `Arrays` |
| **LeetCode Tags** | `Array` · `Hash Table` · `Graph Theory` |
| **Solution File** | [`0997-find-the-town-judge.java`](./0997-find-the-town-judge.java) |

---

## Problem Description

In a town, there are `n` people labeled from `1` to `n`. There is a rumor that one of these people is secretly the town judge.

If the town judge exists, then:

	- The town judge trusts nobody.

	- Everybody (except for the town judge) trusts the town judge.

	- There is exactly one person that satisfies properties **1** and **2**.

You are given an array `trust` where `trust[i] = [a_(i), b_(i)]` representing that the person labeled `a_(i)` trusts the person labeled `b_(i)`. If a trust relationship does not exist in `trust` array, then such a trust relationship does not exist.

Return *the label of the town judge if the town judge exists and can be identified, or return*`-1`*otherwise*.

## Examples & Test Cases

**Example 1:**

```text
Input: n = 2, trust = [[1,2]]
Output: 2
```

**Example 2:**

```text
Input: n = 3, trust = [[1,3],[2,3]]
Output: 3
```

**Example 3:**

```text
Input: n = 3, trust = [[1,3],[2,3],[3,1]]
Output: -1
```

### Raw Sample Test Cases
```text
2
[[1,2]]
---
3
[[1,3],[2,3]]
---
3
[[1,3],[2,3],[3,1]]
```

## Constraints

- `1 <= n <= 1000`
- - `0 <= trust.length <= 10^(4)`
- - `trust[i].length == 2`
- - All the pairs of `trust` are **unique**.
- - `a_(i) != b_(i)`
- - `1 <= a_(i), b_(i) <= n`

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 3 ms |
| **Memory** | 53.2 MB |
| **Language** | Java |
| **Synced At** | 2026-12-30T15:29:21.871Z |

---

[← Back to Repository Dashboard](../../../README.md)
