SELECT
    register.contest_id,
    ROUND(
        COUNT(DISTINCT register.user_id) * 100.0 /
        (SELECT COUNT(*) FROM users),
        2
    ) AS percentage
FROM Register
GROUP BY register.contest_id
ORDER BY percentage DESC, register.contest_id ASC;