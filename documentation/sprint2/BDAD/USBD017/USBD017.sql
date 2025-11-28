CREATE OR REPLACE FUNCTION register_order(
    -- Parâmetros
    p_clientID IN NUMBER,
    p_productID IN VARCHAR2,
    p_quantityOrder IN NUMBER,
    p_dateOrder IN DATE,
    p_dateDelivery IN DATE
) RETURN NUMBER IS
    -- Variáveis Locais
    v_orderID NUMBER;
    v_clientStatus VARCHAR2(255);
    v_clientExists NUMBER;
    v_productExists NUMBER;
BEGIN

-- Select para verificar se o cliente existe
SELECT COUNT(*) INTO v_clientExists
FROM CLIENT
WHERE idClient = p_clientID;

-- Se o cliente não existir, lança um erro
IF v_clientExists = 0 THEN
    RAISE_APPLICATION_ERROR(-20001, 'Client does not exist');
END IF;

-- Select para verificar se o cliente está ativo
SELECT status INTO v_clientStatus
FROM CLIENT
WHERE idClient = p_clientID;

-- Se o cliente não estiver ativo, lança um erro
IF v_clientStatus != 'ACTIVE' THEN
    RAISE_APPLICATION_ERROR(-20002, 'Client is not active');
END IF;

-- Select para verificar se o produto existe
SELECT COUNT(*) INTO v_productExists
FROM PRODUCT
WHERE productID = p_productID;

-- Se o produto não existir, lança um erro
IF v_productExists = 0 THEN
        RAISE_APPLICATION_ERROR(-20002, 'Product does not exist in the current line-up');
END IF;

-- Obtêm o próximo ID de order, substituindo NULL por 0 e incrementando 1
SELECT NVL(MAX(oID), 0) + 1 INTO v_orderID FROM ORDERS;

-- Insere a order na base de dados
INSERT INTO ORDERS(oID, clientID, productID, quantityOrder, dateOrder, dateDelivery)
VALUES (v_orderID, p_clientID, p_productID, p_quantityOrder, p_dateOrder, p_dateDelivery);

-- Retorna o ID da order
RETURN v_orderID;
-- Tratamento de exceções
EXCEPTION
    WHEN OTHERS THEN
        RAISE_APPLICATION_ERROR(-20003, 'An error occurred while registering the order: ' || SQLERRM);
END register_order;
/


-- Testes

DECLARE
v_orderID1 NUMBER;
v_orderID2 NUMBER;
v_orderID3 NUMBER;
BEGIN
    -- Teste 1: Cliente ativo e produto existente
BEGIN
        v_orderID1 := register_order(
            p_clientID => 785,
            p_productID => 'AS12945S22',
            p_quantityOrder => 10,
            p_dateOrder => TO_DATE('2024-09-15', 'YYYY-MM-DD'),
            p_dateDelivery => TO_DATE('2024-09-25', 'YYYY-MM-DD')
        );
        DBMS_OUTPUT.PUT_LINE('Order ID (Test 1 - Ok, Ok): ' || v_orderID1);
EXCEPTION
        WHEN OTHERS THEN
            DBMS_OUTPUT.PUT_LINE('Error in Test 1 (Ok, Ok): ' || SQLERRM);
END;

    -- Teste 2: Cliente inativo/inexistente e produto existente
BEGIN
        v_orderID2 := register_order(
            p_clientID => 7851111,
            p_productID => 'AS12945S22',
            p_quantityOrder => 10,
            p_dateOrder => TO_DATE('2024-09-15', 'YYYY-MM-DD'),
            p_dateDelivery => TO_DATE('2024-09-25', 'YYYY-MM-DD')
        );
        DBMS_OUTPUT.PUT_LINE('Order ID (Test 2 - Not Ok, Ok): ' || v_orderID2);
EXCEPTION
        WHEN OTHERS THEN
            DBMS_OUTPUT.PUT_LINE('Error in Test 2 (Not Ok, Ok): ' || SQLERRM);
END;

    -- Teste 3: Cliente ativo e produto inexistente
BEGIN
        v_orderID3 := register_order(
            p_clientID => 785,
            p_productID => 'AS12945S221111',
            p_quantityOrder => 10,
            p_dateOrder => TO_DATE('2024-09-15', 'YYYY-MM-DD'),
            p_dateDelivery => TO_DATE('2024-09-25', 'YYYY-MM-DD')
        );
        DBMS_OUTPUT.PUT_LINE('Order ID (Test 3 - Ok, Not Ok): ' || v_orderID3);
EXCEPTION
        WHEN OTHERS THEN
            DBMS_OUTPUT.PUT_LINE('Error in Test 3 (Ok, Not Ok): ' || SQLERRM);
END;
END;
/