-- Pattern: Sorting and grouping
-- Time: O(n) full scan

SELECT author_id AS id
FROM Views
WHERE author_id = viewer_id
GROUP BY author_id
ORDER BY author_id ASC;