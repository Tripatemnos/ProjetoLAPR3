SELECT
    p.partID,
    p.descriptionPart,
    s.suplierID,
    s.suplierName,
    SUM(st.reservedParts) AS totalReservedParts
FROM
    Stock st
        JOIN
    Part p ON st.PartpartID = p.partID
        JOIN
    Suplier s ON st.SupliersuplierID = s.suplierID
WHERE
    st.reservedParts > 0
GROUP BY
    p.partID,
    p.descriptionPart,
    s.suplierID,
    s.suplierName;