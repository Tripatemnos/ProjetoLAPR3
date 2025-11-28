SELECT p.productID, p.nameP
FROM PRODUCT p
         JOIN BOM b ON p.productID = b.productID
         JOIN WORKSTATION ws ON b.materialID = ws.wsIDW
GROUP BY p.productID, p.nameP

// TODO finish the user story