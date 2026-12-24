# [155. Min Stack](https://leetcode.com/problems/min-stack/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Design%20Data%20Structures-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Design Data Structures |
| **Secondary Topics** | `Stack` |
| **LeetCode Tags** | `Stack` · `Design` |
| **Solution File** | [`0155-min-stack.java`](./0155-min-stack.java) |

---

## Problem Description

Design a stack that supports push, pop, top, and retrieving the minimum element in constant time.

Implement the `MinStack` class:

	- `MinStack()` initializes the stack object.

	- `void push(int value)` pushes the element `value` onto the stack.

	- `void pop()` removes the element on the top of the stack.

	- `int top()` gets the top element of the stack.

	- `int getMin()` retrieves the minimum element in the stack.

You must implement a solution with `O(1)` time complexity for each function.

## Examples & Test Cases

**Example 1:**

```text
Input
["MinStack","push","push","push","getMin","pop","top","getMin"]
[[],[-2],[0],[-3],[],[],[],[]]

Output
[null,null,null,null,-3,null,0,-2]

Explanation
MinStack minStack = new MinStack();
minStack.push(-2);
minStack.push(0);
minStack.push(-3);
minStack.getMin(); // return -3
minStack.pop();
minStack.top();    // return 0
minStack.getMin(); // return -2
```

### Raw Sample Test Cases
```text
["MinStack","push","push","push","getMin","pop","top","getMin"]
[[],[-2],[0],[-3],[],[],[],[]]
```

## Constraints

- `-2^(31) <= val <= 2^(31) - 1`
- - Methods `pop`, `top` and `getMin` operations will always be called on **non-empty** stacks.
- - At most `3 * 10^(4)` calls will be made to `push`, `pop`, `top`, and `getMin`.

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(1)` *(estimated)* |
| **Space Complexity** | `O(1)` *(estimated)* |
| **Runtime** | 25 ms (Beats 100.0%) |
| **Memory** | 104 MB (Beats 8.9%) |
| **Language** | Java |
| **Synced At** | 2026-12-24T06:09:13.468Z |

## Hints
<details>
<summary>Hint 1</summary>

Consider each node in the stack having a minimum value. (Credits to @aakarshmadhavan)

</details>

---

[← Back to Repository Dashboard](../../../README.md)
