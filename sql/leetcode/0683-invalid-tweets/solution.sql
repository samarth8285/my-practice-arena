-- Pattern: Filter rows based on a condition
-- Time: O(n) full scan

SELECT tweet_id
FROM Tweets
WHERE LENGTH(content) > 15;