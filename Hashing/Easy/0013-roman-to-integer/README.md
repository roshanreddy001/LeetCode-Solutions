# [13. Roman to Integer](https://leetcode.com/problems/roman-to-integer/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-22c55e?style=flat-square) ![Topic](https://img.shields.io/badge/Topic-Hashing-3b82f6?style=flat-square) ![Language](https://img.shields.io/badge/Language-Java-6366f1?style=flat-square)

| Attribute | Details |
| --- | --- |
| **Difficulty** | Easy |
| **Primary Topic** | Hashing |
| **Secondary Topics** | `Math and Number Theory`, `Strings` |
| **LeetCode Tags** | `Hash Table` · `Math` · `String` |
| **Solution File** | [`0013-roman-to-integer.java`](./0013-roman-to-integer.java) |

---

## Problem Description

Roman numerals are represented by seven different symbols: `I`, `V`, `X`, `L`, `C`, `D` and `M`.

```text
Symbol       Value
I             1
V             5
X             10
L             50
C             100
D             500
M             1000
```

For example, `2` is written as `II` in Roman numeral, just two ones added together. `12` is written as `XII`, which is simply `X + II`. The number `27` is written as `XXVII`, which is `XX + V + II`.

Roman numerals are usually written largest to smallest from left to right. However, the numeral for four is not `IIII`. Instead, the number four is written as `IV`. Because the one is before the five we subtract it making four. The same principle applies to the number nine, which is written as `IX`. There are six instances where subtraction is used:

	- `I` can be placed before `V` (5) and `X` (10) to make 4 and 9. 

	- `X` can be placed before `L` (50) and `C` (100) to make 40 and 90. 

	- `C` can be placed before `D` (500) and `M` (1000) to make 400 and 900.

Given a roman numeral, convert it to an integer.

## Examples & Test Cases

**Example 1:**

```text
Input: s = "III"
Output: 3
Explanation: III = 3.
```

**Example 2:**

```text
Input: s = "LVIII"
Output: 58
Explanation: L = 50, V= 5, III = 3.
```

**Example 3:**

```text
Input: s = "MCMXCIV"
Output: 1994
Explanation: M = 1000, CM = 900, XC = 90 and IV = 4.
```

### Raw Sample Test Cases
```text
"III"
---
"LVIII"
---
"MCMXCIV"
```

## Constraints

- `1 <= s.length <= 15`
- - `s` contains only the characters `('I', 'V', 'X', 'L', 'C', 'D', 'M')`.
- - It is **guaranteed** that `s` is a valid roman numeral in the range `[1, 3999]`.

---

## Complexity & Submission Metrics

| Metric | Value |
| --- | --- |
| **Time Complexity** | `O(n)` *(estimated)* |
| **Space Complexity** | `O(n)` *(estimated)* |
| **Runtime** | 8 ms (Beats 27.7%) |
| **Memory** | 45.8 MB (Beats 77.3%) |
| **Language** | Java |
| **Synced At** | 2026-12-01T11:46:43.399Z |

## Hints
<details>
<summary>Hint 1</summary>

Problem is simpler to solve by working the string from back to front and using a map.

</details>

---

[← Back to Repository Dashboard](../../../README.md)
