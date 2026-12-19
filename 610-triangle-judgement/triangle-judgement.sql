# Write your MySQL query statement below
SELECT x,y,z , (
    IF(
        x>y,
        IF(
            x>z,
            IF(
                y+z>x,
                "Yes",
                "No"
            ),
            IF(
               x+y>z,
                "Yes",
                "No" 
            )
        ),
        IF(
            y>z,
            IF(
                x+z>y,
                "Yes",
                "No" 
            ),
            IF(
               x+y>z,
                "Yes",
                "No" 
            )
        )

    )
) AS triangle
FROM Triangle