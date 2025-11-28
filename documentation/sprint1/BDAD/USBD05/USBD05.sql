SELECT
    productID,
    clientID,
    quantityOrder,
    dateDelivery
FROM
    ORDERS
WHERE
    dateDelivery BETWEEN TO_DATE('15/09/2024', 'DD/MM/YYYY') AND TO_DATE('25/09/2024', 'DD/MM/YYYY')
ORDER BY
    productID,
    dateDelivery;