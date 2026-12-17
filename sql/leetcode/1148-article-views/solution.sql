-- Pattern: Filtering + DISTINCT
-- Time: O(n log n) due to DISTINCT and ORDER BY

SELECT DISTINCT author_id AS id
FROM Views
WHERE author_id = viewer_id
ORDER BY author_id ASC;