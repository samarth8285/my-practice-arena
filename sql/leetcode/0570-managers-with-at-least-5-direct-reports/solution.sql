-- Pattern: CTE, Group By, Join
-- Time: O(n)

WITH manager_with_reporties AS (
    SELECT managerId, COUNT(managerId) AS count_of_reporties
    FROM Employee
    GROUP BY managerId
)

SELECT e.name
FROM Employee e
JOIN manager_with_reporties m
ON e.id = m.managerId
WHERE m.count_of_reporties >= 5;