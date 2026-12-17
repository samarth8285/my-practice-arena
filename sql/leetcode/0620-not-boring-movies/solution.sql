-- Pattern: Modulo operation and filtering and sorting
-- Time: O(n log n) due to ORDER BY

SELECT *
FROM Cinema
WHERE id % 2 = 1 AND description <> "boring"
ORDER BY rating DESC;