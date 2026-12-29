# Second Highest Salary

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Table: `Employee`

```
+-------------+------+
| Column Name | Type |
+-------------+------+
| id | int |
| salary | int |
+-------------+------+
id is the primary key (column with unique values) for this table.
Each row of this table contains information about the salary of an employee.

```

 

Write a solution to find the second highest **distinct** salary from the `Employee` table. If there is no second highest salary, return `null (return None in Pandas)`.

The result format is in the following example.

 

 **Example 1:** 

```
Input: 
Employee table:
+----+--------+
| id | salary |
+----+--------+
| 1 | 100 |
| 2 | 200 |
| 3 | 300 |
+----+--------+
Output: 
+---------------------+
| SecondHighestSalary |
+---------------------+
| 200 |
+---------------------+

```

 **Example 2:** 

```
Input: 
Employee table:
+----+--------+
| id | salary |
+----+--------+
| 1 | 100 |
+----+--------+
Output: 
+---------------------+
| SecondHighestSalary |
+---------------------+
| null |
+---------------------+

```

## Solution

**Language:** SQL  
**Runtime:** 232 ms (beats 82.70%)  
**Memory:** 0B (beats 100.00%)  
**Submitted:** 2026-12-29T06:31:47.014Z  

```sql
# Write your MySQL query statement below
SELECT MAX(salary) AS SecondHighestSalary
FROM Employee 
WHERE salary < (SELECT MAX(salary) FROM Employee);


```

---

[View on LeetCode](https://leetcode.com/problems/second-highest-salary/)