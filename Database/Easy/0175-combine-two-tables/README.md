# [175. Combine Two Tables](https://leetcode.com/problems/combine-two-tables/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-22c55e?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Database-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-MySQL-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Easy |
| **Primary Topic** | Database |
| **Secondary Topics** | None |
| **LeetCode Tags** | `Database` |
| **Solution File** | [`0175-combine-two-tables.sql`](./0175-combine-two-tables.sql) |

---

## Problem Description

Table: `Person`

```text
+-------------+---------+
| Column Name | Type    |
+-------------+---------+
| personId    | int     |
| lastName    | varchar |
| firstName   | varchar |
+-------------+---------+
personId is the primary key (column with unique values) for this table.
This table contains information about the ID of some persons and their first and last names.
```

 

Table: `Address`

```text
+-------------+---------+
| Column Name | Type    |
+-------------+---------+
| addressId   | int     |
| personId    | int     |
| city        | varchar |
| state       | varchar |
+-------------+---------+
addressId is the primary key (column with unique values) for this table.
Each row of this table contains information about the city and state of one person with ID = PersonId.
```

 

Write a solution to report the first name, last name, city, and state of each person in the `Person` table. If the address of a `personId` is not present in the `Address` table, report `null` instead.

Return the result table in **any order**.

The result format is in the following example.

## Examples & Test Cases

**Example 1:**

```text
Input: 
Person table:
+----------+----------+-----------+
| personId | lastName | firstName |
+----------+----------+-----------+
| 1        | Wang     | Allen     |
| 2        | Alice    | Bob       |
+----------+----------+-----------+
Address table:
+-----------+----------+---------------+------------+
| addressId | personId | city          | state      |
+-----------+----------+---------------+------------+
| 1         | 2        | New York City | New York   |
| 2         | 3        | Leetcode      | California |
+-----------+----------+---------------+------------+
Output: 
+-----------+----------+---------------+----------+
| firstName | lastName | city          | state    |
+-----------+----------+---------------+----------+
| Allen     | Wang     | Null          | Null     |
| Bob       | Alice    | New York City | New York |
+-----------+----------+---------------+----------+
Explanation: 
There is no address in the address table for the personId = 1 so we return null in their city and state.
addressId = 1 contains information about the address of personId = 2.
```

### Raw Sample Test Cases
```text
{"headers":{"Person":["personId","lastName","firstName"],"Address":["addressId","personId","city","state"]},"rows":{"Person":[[1,"Wang","Allen"],[2,"Alice","Bob"]],"Address":[[1,2,"New York City","New York"],[2,3,"Leetcode","California"]]}}
```

## Constraints

_See problem statement on LeetCode for constraints._

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(1)` *(estimated)* |
| **Space Complexity** | `O(1)` *(estimated)* |
| **Runtime** | 428 ms (Beats 55.5%) |
| **Memory** | 0B (Beats 100.0%) |
| **Language** | MySQL |
| **Synced At** | 2026-12-19T04:52:42.183Z |

---

[← Back to Repository Dashboard](../../../README.md)
