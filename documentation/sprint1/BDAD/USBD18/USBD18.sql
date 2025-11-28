CREATE OR REPLACE FUNCTION deactivate_client(p_client_id IN NUMBER)
RETURN VARCHAR2 IS
    v_pending_orders NUMBER;
BEGIN
SELECT COUNT(*) INTO v_pending_orders
FROM ORDERS
WHERE clientID = p_client_id
  AND dateDelivery > SYSDATE;

IF v_pending_orders > 0 THEN
        RETURN 'Error: The customer has pending orders and cannot be deactivated.';
ELSE
UPDATE CLIENT
SET status = 'INACTIVE'
WHERE idClient = p_client_id;

RETURN 'Success: The customer has been deactivated.';
END IF;
EXCEPTION
    WHEN OTHERS THEN
        RETURN 'Error: ' || SQLERRM;
END;
/

DECLARE
v_result VARCHAR2(100);
BEGIN
    -- Test 1: Deactivate a client with no pending orders
BEGIN
        v_result := deactivate_client(657);
        DBMS_OUTPUT.PUT_LINE('Test 1 (No pending orders): ' || v_result);
EXCEPTION
        WHEN OTHERS THEN
            DBMS_OUTPUT.PUT_LINE('Error in Test 1 (No pending orders): ' || SQLERRM);
END;

    -- Test 2: Deactivate a client with pending orders
BEGIN
        v_result := deactivate_client(785);
        DBMS_OUTPUT.PUT_LINE('Test 2 (Pending orders): ' || v_result);
EXCEPTION
        WHEN OTHERS THEN
            DBMS_OUTPUT.PUT_LINE('Error in Test 2 (Pending orders): ' || SQLERRM);
END;

    -- Test 3: Deactivate a non-existent client
BEGIN
        v_result := deactivate_client(999999);
        DBMS_OUTPUT.PUT_LINE('Test 3 (Non-existent client): ' || v_result);
EXCEPTION
        WHEN OTHERS THEN
            DBMS_OUTPUT.PUT_LINE('Error in Test 3 (Non-existent client): ' || SQLERRM);
END;
END;
/