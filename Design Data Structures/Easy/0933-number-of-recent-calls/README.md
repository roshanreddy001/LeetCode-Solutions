# [933. Number of Recent Calls](https://leetcode.com/problems/number-of-recent-calls/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-22c55e?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Design%20Data%20Structures-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Easy |
| **Primary Topic** | Design Data Structures |
| **Secondary Topics** | `Queue` |
| **LeetCode Tags** | `Design` · `Queue` · `Data Stream` |
| **Solution File** | [`0933-number-of-recent-calls.java`](./0933-number-of-recent-calls.java) |

---

## Problem Description

You have a `RecentCounter` class which counts the number of recent requests within a certain time frame.

Implement the `RecentCounter` class:

	- `RecentCounter()` Initializes the counter with zero recent requests.

	- `int ping(int t)` Adds a new request at time `t`, where `t` represents some time in milliseconds, and returns the number of requests that have happened in the inclusive range `[t - 3000, t]`, that is, the new request plus every earlier request that is no more than `3000` milliseconds older.

It is **guaranteed** that every call to `ping` uses a strictly larger value of `t` than the previous call.

## Examples & Test Cases

**Example 1:**

```text
Input
["RecentCounter", "ping", "ping", "ping", "ping"]
[[], [1], [100], [3001], [3002]]
Output
[null, 1, 2, 3, 3]

Explanation
RecentCounter recentCounter = new RecentCounter();
recentCounter.ping(1);     // requests = [1], range is [-2999,1], return 1
recentCounter.ping(100);   // requests = [1, 100], range is [-2900,100], return 2
recentCounter.ping(3001);  // requests = [1, 100, 3001], range is [1,3001], return 3
recentCounter.ping(3002);  // requests = [1, 100, 3001, 3002], range is [2,3002], return 3
```

### Raw Sample Test Cases
```text
["RecentCounter","ping","ping","ping","ping"]
[[],[1],[100],[3001],[3002]]
```

## Constraints

- `1 <= t <= 10^(9)`
- - Each test case will call `ping` with **strictly increasing** values of `t`.
- - At most `10^(4)` calls will be made to `ping`.

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 22 ms (Beats 61.8%) |
| **Memory** | 50.5 MB (Beats 82.4%) |
| **Language** | Java |
| **Synced At** | 2026-12-13T12:27:14.689Z |

---

[← Back to Repository Dashboard](../../../README.md)
