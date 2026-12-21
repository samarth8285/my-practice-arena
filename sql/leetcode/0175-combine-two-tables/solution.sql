-- Pattern: Left Join
-- Time: O(n)

SELECT firstName, lastName, city, state
FROM Person
LEFT JOIN Address
ON Person.personId = Address.personId;