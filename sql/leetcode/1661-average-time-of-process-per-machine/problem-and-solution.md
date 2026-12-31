# 1661 Average Time of Process per Machine
## Problem
There is a factory website that has several machines, each running one or more processes. Write a solution to find the average time each machine takes to complete a process.

The time to complete a process is the 'end' timestamp minus the 'start' timestamp. The average time is calculated by the total time to complete every process on the machine divided by the number of processes that were run on that machine.

The resulting table should have the machine_id along with the average time as processing_time, which should be rounded to 3 decimal places.

**Link:** https://leetcode.com/problems/average-time-of-process-per-machine/

## Solution

~~~sql
WITH Process_Time AS (
    SELECT s.machine_id, s.process_id, (e.timestamp - s.timestamp) AS total_time_taken
    FROM Activity s
    JOIN Activity e
    ON s.machine_id = e.machine_id AND s.process_id = e.process_id AND s.activity_type = 'start' AND e.activity_type = 'end'
)

SELECT machine_id, ROUND(AVG(total_time_taken), 3) AS processing_time
FROM Process_Time
GROUP BY machine_id;
~~~

**Pattern:** Self Join and Group By and aggregate function

**Time Complexity:** O(nlogn) where n is the number of rows in the Activity table

## Explanation
I first got the total time taken to complete a process using CTE (Common Table Expression) and SELF JOIN. Once I got that as a intermediate result I grouped it on the machine id and got the average time of the processes.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 209 ms | 80.72% |