-- Criação da função ReserveMaterialsForOrder
CREATE OR REPLACE FUNCTION ReserveMaterialsForOrder (
    p_order_id IN NUMBER -- Parâmetro de entrada que identifica o pedido
) RETURN BOOLEAN -- Retorna um valor booleano indicando sucesso ou falha
IS
    v_product_id VARCHAR2(255); -- Armazena o ID do produto
    v_quantity_order NUMBER; -- Armazena a quantidade do pedido
    v_part_id VARCHAR2(255); -- Armazena o ID da peça
    v_quantity_bom NUMBER; -- Armazena a quantidade da peça necessária conforme BOM (Bill of Materials)
    v_quantity_stocked NUMBER; -- Armazena a quantidade da peça em estoque
    v_reserved_parts NUMBER; -- Armazena a quantidade já reservada da peça
    v_total_reserved NUMBER; -- Armazena o total necessário para o pedido
    v_can_fulfill BOOLEAN := TRUE; -- Indica se o pedido pode ser atendido
BEGIN
    DBMS_OUTPUT.ENABLE;

    -- Verifica se o ID do pedido foi fornecido
    IF p_order_id IS NULL THEN
        DBMS_OUTPUT.PUT_LINE('Order ID must be provided.'); -- Mensagem de erro
        RAISE_APPLICATION_ERROR(-20002, 'Order ID must be provided.'); -- Lança erro
END IF;

    -- Declaração para verificar se o pedido existe
    DECLARE
v_exists NUMBER; -- Variável para armazenar o resultado da verificação
BEGIN
        -- Verifica se o pedido existe na tabela "Order"
SELECT COUNT(*)
INTO v_exists
FROM "Order"
WHERE oID = p_order_id;

-- Se o pedido não existir, lança erro
IF v_exists = 0 THEN
            DBMS_OUTPUT.PUT_LINE('Order ID does not exist: ' || p_order_id); -- Mensagem de erro
            RAISE_APPLICATION_ERROR(-20003, 'Order ID does not exist.'); -- Lança erro
END IF;
END;

    -- Confirma que o pedido existe
    DBMS_OUTPUT.PUT_LINE('Order ID: ' || p_order_id || ' exists.');

    -- Cursor para obter o produto e a quantidade do pedido
FOR order_rec IN (
        SELECT idProduct, quantityOrder 
        FROM "Order" 
        WHERE oID = p_order_id
    ) LOOP
        v_product_id := order_rec.idProduct; -- Armazena o ID do produto
        v_quantity_order := order_rec.quantityOrder; -- Armazena a quantidade do pedido

        DBMS_OUTPUT.PUT_LINE('Processing product: ' || v_product_id || ' with quantity: ' || v_quantity_order);

        -- Cursor para obter as peças e quantidades necessárias do BOM
FOR bom_rec IN (
            SELECT PartpartID, quantity 
            FROM BOM 
            WHERE idProduct = v_product_id
        ) LOOP
            v_part_id := bom_rec.PartpartID; -- Armazena o ID da peça
            v_quantity_bom := bom_rec.quantity; -- Armazena a quantidade necessária da peça

            -- Recupera a quantidade em estoque e reservada da peça
BEGIN
SELECT quantityStocked, reservedParts
INTO v_quantity_stocked, v_reserved_parts
FROM Stock
WHERE PartpartID = v_part_id
    FOR UPDATE;

-- Calcula o total necessário para o pedido
v_total_reserved := v_quantity_order * v_quantity_bom;

                DBMS_OUTPUT.PUT_LINE('Part: ' || v_part_id || ', Stocked: ' || v_quantity_stocked || 
                                     ', Reserved: ' || v_reserved_parts || ', Needed: ' || v_total_reserved);

                -- Verifica se há estoque suficiente para atender ao pedido
                IF v_quantity_stocked - v_reserved_parts < v_total_reserved THEN
                    v_can_fulfill := FALSE; -- Indica que o pedido não pode ser atendido
                    DBMS_OUTPUT.PUT_LINE('Insufficient stock for part: ' || v_part_id);
                    EXIT; -- Sai do loop
END IF;
EXCEPTION
                -- Trata o caso em que a peça não é encontrada no estoque
                WHEN NO_DATA_FOUND THEN
                    DBMS_OUTPUT.PUT_LINE('No stock data found for part: ' || v_part_id);
                    v_can_fulfill := FALSE; -- Indica que o pedido não pode ser atendido
                    EXIT; -- Sai do loop
END;
END LOOP;

        -- Se o pedido puder ser atendido, reserva as peças
        IF v_can_fulfill THEN
            FOR bom_rec IN (
                SELECT PartpartID, quantity 
                FROM BOM 
                WHERE idProduct = v_product_id
            ) LOOP
                v_part_id := bom_rec.PartpartID; -- Armazena o ID da peça
                v_quantity_bom := bom_rec.quantity; -- Armazena a quantidade necessária da peça

                -- Calcula o total necessário para o pedido
                v_total_reserved := v_quantity_order * v_quantity_bom;

                -- Atualiza a quantidade reservada no estoque
UPDATE Stock
SET reservedParts = reservedParts + v_total_reserved
WHERE PartpartID = v_part_id;

DBMS_OUTPUT.PUT_LINE('Reserved ' || v_total_reserved || ' of part: ' || v_part_id);
END LOOP;
ELSE
            -- Caso não seja possível atender ao pedido
            DBMS_OUTPUT.PUT_LINE('Order cannot be fulfilled due to insufficient stock.');
RETURN FALSE; -- Retorna falha
END IF;
END LOOP;

    -- Indica que o pedido foi reservado com sucesso
    DBMS_OUTPUT.PUT_LINE('Order successfully reserved.');
RETURN TRUE; -- Retorna sucesso
EXCEPTION
    -- Captura qualquer erro inesperado
    WHEN OTHERS THEN
        DBMS_OUTPUT.PUT_LINE('Error occurred: ' || SQLERRM); -- Mensagem de erro
RETURN FALSE; -- Retorna falha
END;
/
