-- Pattern: Left Join
-- Time: O(n + m), where n is the number of employees and m is the number of unique identifiers

SELECT u.unique_id, e.name
FROM Employees e
LEFT JOIN EmployeeUNI u
ON e.id = u.id;