SELECT MP.MEMBER_NAME, RR.REVIEW_TEXT, RR.REVIEW_DATE
FROM REST_REVIEW RR JOIN MEMBER_PROFILE MP
ON RR.MEMBER_ID= MP.MEMBER_ID
WHERE RR.MEMBER_ID IN (SELECT MEMBER_ID
                    FROM REST_REVIEW
                    GROUP BY MEMBER_ID
                    HAVING COUNT(*) = (
                        SELECT MAX(CNT)
                        FROM (SELECT COUNT(*) CNT
                             FROM REST_REVIEW
                             GROUP BY MEMBER_ID) T
                    ))
ORDER BY RR.REVIEW_DATE, RR.REVIEW_TEXT;