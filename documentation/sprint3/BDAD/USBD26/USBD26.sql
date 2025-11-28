CREATE
OR REPLACE FUNCTION CheckOrderMaterials(order_id IN INTEGER)
RETURN VARCHAR2 IS
    insufficient_materials_count NUMBER;
    order_exists_count
NUMBER;
BEGIN
SELECT COUNT(*)
INTO order_exists_count
FROM "Order"
WHERE oID = order_id;

IF
order_exists_count = 0 THEN
        RETURN 'Order does not exist.';
END IF;

SELECT COUNT(*)
INTO insufficient_materials_count
FROM BOM b
         JOIN Stock s ON b.PartpartID = s.PartpartID
         JOIN "Order" o ON b.idProduct = o.idProduct
WHERE o.oID = order_id
  AND (s.quantityStocked - s.reservedParts) < (b.quantity * o.quantityOrder);

IF
insufficient_materials_count > 0 THEN
        RETURN 'Insufficient stock for some materials.';
ELSE
        RETURN 'All materials are available in stock.';
END IF;
END;
/

--teste 2 : pedido válido e stock insuficiente
SELECT CheckOrderMaterials(1)
FROM dual;

--teste 3 : pedido inválido
SELECT CheckOrderMaterials(999)
FROM dual;


