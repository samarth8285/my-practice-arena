-- Pattern: Left Join
-- Time: O(n + m), where n is the number of rows in Person table and m is the number of rows in Address table

SELECT p.firstName, p.lastName, a.city, a.state
FROM Person p
LEFT JOIN Address a
ON p.personId = a.personId;