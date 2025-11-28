CREATE OR REPLACE FUNCTION get_product_parts(
    p_productID IN VARCHAR2
) RETURN SYS_REFCURSOR IS
    -- Variáveis Locais
    v_cursor SYS_REFCURSOR;
    v_count NUMBER;
BEGIN
-- Verifica se o ID do produto é válido
SELECT COUNT(*)
INTO v_count
FROM PRODUCT
WHERE productID = p_productID;

IF v_count = 0 THEN
        RAISE_APPLICATION_ERROR(-20001, 'Invalid product ID');
END IF;

-- Verifica se existem partes para o produto
SELECT COUNT(*)
INTO v_count
FROM BOM
WHERE productID = p_productID;

IF v_count = 0 THEN
        RAISE_APPLICATION_ERROR(-20002, 'No parts found for the given product ID');
END IF;

-- Abre o cursor para retornar as partes do produto
OPEN v_cursor FOR
-- Query para obter as partes do produto e a quantidade total
SELECT
    partID,
    SUM(quantityBOM) AS total_quantity
FROM
    (SELECT DISTINCT partID, quantityBOM
     FROM BOM
              START WITH productID = p_productID
     CONNECT BY PRIOR partID = productID)
GROUP BY
    partID;
-- Retorna o cursor
RETURN v_cursor;
END get_product_parts;
/
DECLARE
v_cursor SYS_REFCURSOR;
    v_partID VARCHAR2(255);
    v_total_quantity NUMBER;
BEGIN
    -- Teste 1: Produto com partes
BEGIN
        v_cursor := get_product_parts('AS12945S22');
        LOOP
FETCH v_cursor INTO v_partID, v_total_quantity;
            EXIT WHEN v_cursor%NOTFOUND;
            DBMS_OUTPUT.PUT_LINE('Part ID: ' || v_partID || ', Total Quantity: ' || v_total_quantity);
END LOOP;
CLOSE v_cursor;
EXCEPTION
        WHEN OTHERS THEN
            DBMS_OUTPUT.PUT_LINE('Error in Test 1: ' || SQLERRM);
END;

    -- Teste 2: Produto sem partes
BEGIN
        v_cursor := get_product_parts('AS12945T22');
        LOOP
FETCH v_cursor INTO v_partID, v_total_quantity;
            EXIT WHEN v_cursor%NOTFOUND;
            DBMS_OUTPUT.PUT_LINE('Part ID: ' || v_partID || ', Total Quantity: ' || v_total_quantity);
END LOOP;
CLOSE v_cursor;
EXCEPTION
        WHEN OTHERS THEN
            DBMS_OUTPUT.PUT_LINE('Error in Test 2: ' || SQLERRM);
END;

    -- Teste 3: Produto inexistente
BEGIN
        v_cursor := get_product_parts('P00000');
        LOOP
FETCH v_cursor INTO v_partID, v_total_quantity;
            EXIT WHEN v_cursor%NOTFOUND;
            DBMS_OUTPUT.PUT_LINE('Part ID: ' || v_partID || ', Total Quantity: ' || v_total_quantity);
END LOOP;
CLOSE v_cursor;
EXCEPTION
        WHEN OTHERS THEN
            DBMS_OUTPUT.PUT_LINE('Error in Test 3: ' || SQLERRM);
END;

    -- Test 4: Produto nulo
BEGIN
        v_cursor := get_product_parts(NULL);
        LOOP
FETCH v_cursor INTO v_partID, v_total_quantity;
            EXIT WHEN v_cursor%NOTFOUND;
            DBMS_OUTPUT.PUT_LINE('Part ID: ' || v_partID || ', Total Quantity: ' || v_total_quantity);
END LOOP;
CLOSE v_cursor;
EXCEPTION
        WHEN OTHERS THEN
            DBMS_OUTPUT.PUT_LINE('Error in Test 4: ' || SQLERRM);
END;

    -- Teste 5: Produto vazio
BEGIN
        v_cursor := get_product_parts('');
        LOOP
FETCH v_cursor INTO v_partID, v_total_quantity;
            EXIT WHEN v_cursor%NOTFOUND;
            DBMS_OUTPUT.PUT_LINE('Part ID: ' || v_partID || ', Total Quantity: ' || v_total_quantity);
END LOOP;
CLOSE v_cursor;
EXCEPTION
        WHEN OTHERS THEN
            DBMS_OUTPUT.PUT_LINE('Error in Test 5: ' || SQLERRM);
END;
END;
/