-- Pattern: Filtering with WHERE
-- Time Complexity: O(n) full scan

SELECT product_id
FROM  Products
WHERE low_fats = 'Y' AND recyclable = 'Y';