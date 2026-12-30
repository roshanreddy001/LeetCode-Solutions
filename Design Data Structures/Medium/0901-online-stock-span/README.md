# [901. Online Stock Span](https://leetcode.com/problems/online-stock-span/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Design%20Data%20Structures-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Design Data Structures |
| **Secondary Topics** | `Monotonic Stack`, `Stack` |
| **LeetCode Tags** | `Stack` · `Design` · `Monotonic Stack` · `Data Stream` |
| **Solution File** | [`0901-online-stock-span.java`](./0901-online-stock-span.java) |

---

## Problem Description

Design an algorithm that collects daily price quotes for some stock and returns **the span** of that stock's price for the current day.

The **span** of the stock's price in one day is the maximum number of consecutive days (starting from that day and going backward) for which the stock price was less than or equal to the price of that day.

	- For example, if the prices of the stock in the last four days are `[7,2,1,2]` and the price of the stock today is 2, then the span of today is 4 because starting from today, the price of the stock was less than or equal to 2 for 4 consecutive days.

	- Also, if the prices of the stock in the last four days is `[7,34,1,2]` and the price of the stock today is `8`, then the span of today is `3` because starting from today, the price of the stock was less than or equal `8` for `3` consecutive days.

Implement the `StockSpanner` class:

	- `StockSpanner()` Initializes the object of the class.

	- `int next(int price)` Returns the **span** of the stock's price given that today's price is `price`.

## Examples & Test Cases

**Example 1:**

```text
Input
["StockSpanner", "next", "next", "next", "next", "next", "next", "next"]
[[], [100], [80], [60], [70], [60], [75], [85]]
Output
[null, 1, 1, 1, 2, 1, 4, 6]

Explanation
StockSpanner stockSpanner = new StockSpanner();
stockSpanner.next(100); // return 1
stockSpanner.next(80);  // return 1
stockSpanner.next(60);  // return 1
stockSpanner.next(70);  // return 2
stockSpanner.next(60);  // return 1
stockSpanner.next(75);  // return 4, because the last 4 prices (including today's price of 75) were less than or equal to today's price.
stockSpanner.next(85);  // return 6
```

### Raw Sample Test Cases
```text
["StockSpanner","next","next","next","next","next","next","next"]
[[],[100],[80],[60],[70],[60],[75],[85]]
```

## Constraints

- `1 <= price <= 10^(5)`
- - At most `10^(4)` calls will be made to `next`.

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(1)` *(estimated)* |
| **Runtime** | 33 ms (Beats 62.9%) |
| **Memory** | 56.2 MB (Beats 17.5%) |
| **Language** | Java |
| **Synced At** | 2026-12-30T15:27:35.722Z |

---

[← Back to Repository Dashboard](../../../README.md)
