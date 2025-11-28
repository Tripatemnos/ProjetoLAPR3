SELECT
    o.oID ,
    o.productID ,
    o.quantityOrder ,
    b.materialID ,
    b.materialDescription ,
    (o.quantityOrder * b.quantityBOM)
FROM
    ORDERS o
        JOIN
    BOM b ON o.productID = b.productID

