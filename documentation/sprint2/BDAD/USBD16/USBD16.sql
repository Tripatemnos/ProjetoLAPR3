CREATE OR REPLACE FUNCTION register_product(
    p_productID IN VARCHAR2,
    p_name IN VARCHAR2,
    p_description IN VARCHAR2,
    p_familyP IN NUMBER
) RETURN VARCHAR2 IS
    v_productExists NUMBER;
BEGIN
    -- Check if the product already exists
    SELECT COUNT(*) INTO v_productExists
    FROM PRODUCT
    WHERE productID = p_productID;

    IF v_productExists > 0 THEN
        RETURN 'Error: Product already exists';
    ELSE
        -- Insert the new product
        INSERT INTO PRODUCT(productID, nameP, description, familyP)
        VALUES (p_productID, p_name, p_description, p_familyP);

        RETURN 'Success: Product registered successfully';
    END IF;
EXCEPTION
    WHEN OTHERS THEN
        RETURN 'Error: ' || SQLERRM;
END register_product;
/
-- Tests

DECLARE
    v_result1 VARCHAR2(255);
    v_result2 VARCHAR2(255);
    v_result3 VARCHAR2(255);
BEGIN
    -- Test 1: Register a new product
    BEGIN
        v_result1 := register_product(
                p_productID => 'P12345',
                p_name => 'Product A',
                p_description => 'Description A',
                p_familyP => 1
                     );
        DBMS_OUTPUT.PUT_LINE('Test 1 Result: ' || v_result1);
    EXCEPTION
        WHEN OTHERS THEN
            DBMS_OUTPUT.PUT_LINE('Error in Test 1: ' || SQLERRM);
    END;

    -- Test 2: Register the same product again (should return error)
    BEGIN
        v_result2 := register_product(
                p_productID => 'P12345',
                p_name => 'Product A',
                p_description => 'Description A',
                p_familyP => 1
                     );
        DBMS_OUTPUT.PUT_LINE('Test 2 Result: ' || v_result2);
    EXCEPTION
        WHEN OTHERS THEN
            DBMS_OUTPUT.PUT_LINE('Error in Test 2: ' || SQLERRM);
    END;

    -- Test 3: Register another new product
    BEGIN
        v_result3 := register_product(
                p_productID => 'P67890',
                p_name => 'Product B',
                p_description => 'Description B',
                p_familyP => 2
                     );
        DBMS_OUTPUT.PUT_LINE('Test 3 Result: ' || v_result3);
    EXCEPTION
        WHEN OTHERS THEN
            DBMS_OUTPUT.PUT_LINE('Error in Test 3: ' || SQLERRM);
    END;
END;
/