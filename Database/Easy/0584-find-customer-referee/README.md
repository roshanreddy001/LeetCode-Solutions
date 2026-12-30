# [584. Find Customer Referee](https://leetcode.com/problems/find-customer-referee/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-22c55e?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Database-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-MySQL-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Easy |
| **Primary Topic** | Database |
| **Secondary Topics** | None |
| **LeetCode Tags** | `Database` |
| **Solution File** | [`0584-find-customer-referee.sql`](./0584-find-customer-referee.sql) |

---

## Problem Description

Table: `Customer`

```text
+-------------+---------+
| Column Name | Type    |
+-------------+---------+
| id          | int     |
| name        | varchar |
| referee_id  | int     |
+-------------+---------+
In SQL, id is the primary key column for this table.
Each row of this table indicates the id of a customer, their name, and the id of the customer who referred them.
```

 

Find the names of the customer that are either:

	- **referred by** any customer with `id != 2`.

	- **not referred by** any customer.

Return the result table in **any order**.

The result format is in the following example.

## Examples & Test Cases

**Example 1:**

```text
Input: 
Customer table:
+----+------+------------+
| id | name | referee_id |
+----+------+------------+
| 1  | Will | null       |
| 2  | Jane | null       |
| 3  | Alex | 2          |
| 4  | Bill | null       |
| 5  | Zack | 1          |
| 6  | Mark | 2          |
+----+------+------------+
Output: 
+------+
| name |
+------+
| Will |
| Jane |
| Bill |
| Zack |
+------+
```

### Raw Sample Test Cases
```text
{"headers":{"Customer":["id","name","referee_id"]},"rows":{"Customer":[[1,"Will",null],[2,"Jane",null],[3,"Alex",2],[4,"Bill",null],[5,"Zack",1],[6,"Mark",2]]}}
```

## Constraints

_See problem statement on LeetCode for constraints._

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(1)` *(estimated)* |
| **Space Complexity** | `O(1)` *(estimated)* |
| **Runtime** | 425 ms |
| **Memory** | 0.0B |
| **Language** | MySQL |
| **Synced At** | 2026-12-30T15:29:33.117Z |

## Hints
<details>
<summary>Hint 1</summary>

Be careful of the NULL value

</details>

---

[← Back to Repository Dashboard](../../../README.md)
