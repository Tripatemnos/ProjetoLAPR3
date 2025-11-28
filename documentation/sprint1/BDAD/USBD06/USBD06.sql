SELECT DISTINCT
    wst.wtID  ,
    ws.nameW
FROM
    ORDERS o
        JOIN
    PRODUCT p ON o.productID = p.productID
        JOIN
    PRODUCTFAMILY pf ON p.familyP = pf.familyID
        JOIN
    BOO b ON pf.familyID = b.familyID
        JOIN
    WORKSTATIONTYPEOPERATION wsto ON b.opIDBOO = wsto.opID
        JOIN
    WORKSTATIONTYPE wst ON wsto.wtID = wst.wtID
        JOIN
    WORKSTATION ws ON wst.wtID = ws.wtIDW
WHERE
        o.oID = 6;


