# [138. Copy List with Random Pointer](https://leetcode.com/problems/copy-list-with-random-pointer/)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-f59e0b?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Linked%20List-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Medium |
| **Primary Topic** | Linked List |
| **Secondary Topics** | `Hashing` |
| **LeetCode Tags** | `Hash Table` · `Linked List` |
| **Solution File** | [`0138-copy-list-with-random-pointer.java`](./0138-copy-list-with-random-pointer.java) |

---

## Problem Description

A linked list of length `n` is given such that each node contains an additional random pointer, which could point to any node in the list, or `null`.

Construct a **deep copy** of the list. The deep copy should consist of exactly `n` **brand new** nodes, where each new node has its value set to the value of its corresponding original node. Both the `next` and `random` pointer of the new nodes should point to new nodes in the copied list such that the pointers in the original list and copied list represent the same list state. **None of the pointers in the new list should point to nodes in the original list**.

For example, if there are two nodes `X` and `Y` in the original list, where `X.random --> Y`, then for the corresponding two nodes `x` and `y` in the copied list, `x.random --> y`.

Return *the head of the copied linked list*.

The linked list is represented in the input/output as a list of `n` nodes. Each node is represented as a pair of `[val, random_index]` where:

	- `val`: an integer representing `Node.val`

	- `random_index`: the index of the node (range from `0` to `n-1`) that the `random` pointer points to, or `null` if it does not point to any node.

Your code will **only** be given the `head` of the original linked list.

## Examples & Test Cases

**Example 1:**

![Problem Diagram](https://assets.leetcode.com/uploads/2019/12/18/e1.png)

```text
Input: head = [[7,null],[13,0],[11,4],[10,2],[1,0]]
Output: [[7,null],[13,0],[11,4],[10,2],[1,0]]
```

**Example 2:**

![Problem Diagram](https://assets.leetcode.com/uploads/2019/12/18/e2.png)

```text
Input: head = [[1,1],[2,1]]
Output: [[1,1],[2,1]]
```

**Example 3:**

**![Problem Diagram](https://assets.leetcode.com/uploads/2019/12/18/e3.png)**

```text
Input: head = [[3,null],[3,0],[3,null]]
Output: [[3,null],[3,0],[3,null]]
```

### Raw Sample Test Cases
```text
[[7,null],[13,0],[11,4],[10,2],[1,0]]
---
[[1,1],[2,1]]
---
[[3,null],[3,0],[3,null]]
```

## Constraints

- `0 <= n <= 1000`
- - `-10^(4) <= Node.val <= 10^(4)`
- - `Node.random` is `null` or is pointing to some node in the linked list.

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 0 ms (Beats 100.0%) |
| **Memory** | 46.1 MB (Beats 30.6%) |
| **Language** | Java |
| **Synced At** | 2026-12-23T05:15:34.952Z |

## Hints
<details>
<summary>Hint 1</summary>

Just iterate the linked list and create copies of the nodes on the go. Since a node can be referenced from multiple nodes due to the random pointers, ensure you are not making multiple copies of the same node.

</details>

<details>
<summary>Hint 2</summary>

You may want to use extra space to keep old_node ---> new_node mapping to prevent creating multiple copies of the same node.

</details>

<details>
<summary>Hint 3</summary>

We can avoid using extra space for old_node ---> new_node mapping by tweaking the original linked list. Simply interweave the nodes of the old and copied list. For example:
Old List: A --> B --> C --> D
InterWeaved List: A --> A' --> B --> B' --> C --> C' --> D --> D'

</details>

<details>
<summary>Hint 4</summary>

The interweaving is done using next pointers and we can make use of interweaved structure to get the correct reference nodes for random pointers.

</details>

---

[← Back to Repository Dashboard](../../../README.md)
