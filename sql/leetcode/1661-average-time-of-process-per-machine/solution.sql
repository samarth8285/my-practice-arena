-- Pattern: Self Join and Group By and aggregate function
-- Time: O(nlogn) where n is the number of rows in the Activity table

WITH Process_Time AS (
    SELECT s.machine_id, s.process_id, (e.timestamp - s.timestamp) AS total_time_taken
    FROM Activity s
    JOIN Activity e
    ON s.machine_id = e.machine_id AND s.process_id = e.process_id AND s.activity_type = 'start' AND e.activity_type = 'end'
)

SELECT machine_id, ROUND(AVG(total_time_taken), 3) AS processing_time
FROM Process_Time
GROUP BY machine_id;