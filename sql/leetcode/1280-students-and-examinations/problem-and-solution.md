# 1280 Students and Examinations
## Problem
Write a solution to find the number of times each student attended each exam.

Return the result table ordered by student_id and subject_name.

**Link:** https://leetcode.com/problems/students-and-examinations/

## Solution

~~~sql
SELECT s.student_id, s.student_name, sub.subject_name, COUNT(e.subject_name) AS attended_exams
FROM Students s
CROSS JOIN Subjects sub
LEFT JOIN Examinations e
ON s.student_id = e.student_id AND sub.subject_name = e.subject_name
GROUP BY s.student_id, s.student_name, sub.subject_name
ORDER BY s.student_id ASC, sub.subject_name ASC;
~~~

**Pattern:** Cross Join with Left Join and Group By

**Time Complexity:** O(n * m), where n is the number of students and m is the number of subjects

## Explanation

I did the cartesian product of the subjects and students so that I can assign each student all the sujects. Then I left joined the Examination table so that we can know which student has appeared for which student. Once I got all the records, I grouped them by id and student name and subject and counted how many time each one appeared for the exam. 

Lastly before returning the result I ordered them by id and name of the student.

## Result

|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 839 ms | 74.07% |