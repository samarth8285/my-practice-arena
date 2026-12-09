-- Pattern: Filtering using WHERE and Conditions

-- Time Complexity: O(n), full table scan

SELECT name, population, area
FROM World
WHERE area >= 3000000 OR population >= 25000000;