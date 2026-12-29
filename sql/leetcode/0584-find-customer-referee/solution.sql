-- Pattern : Filtering with WHERE and handling NULL
-- Time: O(n)

SELECT name
FROM Customer
WHERE referee_id <> 2 OR referee_id IS NULL;