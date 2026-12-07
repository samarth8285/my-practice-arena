-- Pattern: Filtering with WHERE
-- Time: O(n) full scan

SELECT product_id
FROM  Products
WHERE low_fats = 'Y' AND recyclable = 'Y';