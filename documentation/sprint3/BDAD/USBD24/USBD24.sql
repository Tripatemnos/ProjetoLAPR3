CREATE OR REPLACE TRIGGER trg_prevent_circular_reference
BEFORE INSERT OR UPDATE ON BOO
FOR EACH ROW
DECLARE
    v_productidProduct VARCHAR(255);
BEGIN
    -- Check if the BOObooId exists
    BEGIN
        SELECT ProductidProduct INTO v_productidProduct
        FROM BOO
        WHERE booId = :NEW.BOObooId;
    EXCEPTION
        WHEN NO_DATA_FOUND THEN
            v_productidProduct := NULL;
    END;

    -- Check if the product is being added as an input in its own BOO
    IF :NEW.ProductidProduct = v_productidProduct THEN
        RAISE_APPLICATION_ERROR(-20003, 'A product cannot be added as an input in its own BOO.');
    END IF;
END;
/
-- Test Scenario 1: Insert a valid BOO record without circular reference
BEGIN
    INSERT INTO BOO(booId, BOObooId, OperationopID, ProductidProduct) VALUES (200, 201, 5647, 'AS12946S22');
    DBMS_OUTPUT.PUT_LINE('Test Scenario 1: Success');
EXCEPTION
    WHEN OTHERS THEN
        DBMS_OUTPUT.PUT_LINE('Test Scenario 1: Failure - ' || SQLERRM);
END;
/


-- Test Scenario 2: Update a BOO record to create a circular reference
BEGIN
    UPDATE BOO SET BOObooId = 200 WHERE booId = 201;
    DBMS_OUTPUT.PUT_LINE('Test Scenario 3: Success');
EXCEPTION
    WHEN OTHERS THEN
        DBMS_OUTPUT.PUT_LINE('Test Scenario 3: Failure - ' || SQLERRM);
END;
/

-- Test Scenario 3: Update a BOO record without creating a circular reference
BEGIN
    UPDATE BOO SET BOObooId = NULL WHERE booId = 201;
    DBMS_OUTPUT.PUT_LINE('Test Scenario 4: Success');
EXCEPTION
    WHEN OTHERS THEN
        DBMS_OUTPUT.PUT_LINE('Test Scenario 4: Failure - ' || SQLERRM);
END;
/