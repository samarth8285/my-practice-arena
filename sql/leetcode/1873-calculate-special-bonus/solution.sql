-- Pattern: Conditional selection using CASE statement
-- Time: O(n log n) due to ORDER BY

SELECT employee_id,
    (
        CASE 
            WHEN employee_id % 2 = 1 AND name NOT LIKE 'M%' THEN salary
            ELSE 0 
        END
    ) AS bonus
FROM Employees
ORDER BY employee_id ASC;