CREATE OR REPLACE FUNCTION get_products_using_all_workstations()
RETURNS TABLE(productID VARCHAR, nameP VARCHAR) AS $$
BEGIN
RETURN QUERY
SELECT p.productID, p.nameP
FROM PRODUCT p
         JOIN BOO b ON p.productID = b.productID
         JOIN WORKSTATIONTYPEOPERATION wto ON b.opIDBOO = wto.opID
GROUP BY p.productID, p.nameP
HAVING COUNT(DISTINCT wto.wtID) = (SELECT COUNT(DISTINCT wtID) FROM WORKSTATIONTYPE);
END;
$$ LANGUAGE plpgsql;

-- Test 1: Check if a product using all workstation types is returned
DO $$
DECLARE
    v_result RECORD;
BEGIN
    FOR v_result IN SELECT * FROM get_products_using_all_workstations() LOOP
        RAISE NOTICE 'Product ID: %, Name: %', v_result.productID, v_result.nameP;
    END LOOP;
END $$;

-- Test 2: Check if no product is returned when no product uses all workstation types
DO $$
DECLARE
    v_result RECORD;
BEGIN
    DELETE FROM WORKSTATIONTYPE WHERE wtID = 'A4578';

    FOR v_result IN SELECT * FROM get_products_using_all_workstations() LOOP
        RAISE NOTICE 'Product ID: %, Name: %', v_result.productID, v_result.nameP;
    END LOOP;

    INSERT INTO WORKSTATIONTYPE(wtID, nameWT) VALUES ('A4578', '600t cold forging stamping press');
END $$;

-- Test 3: Check if the function handles an empty database correctly
DO $$
DECLARE
    v_result RECORD;
BEGIN
    -- Temporarily clear the PRODUCT table to simulate the condition
    DELETE FROM PRODUCT;

    FOR v_result IN SELECT * FROM get_products_using_all_workstations() LOOP
        RAISE NOTICE 'Product ID: %, Name: %', v_result.productID, v_result.nameP;
    END LOOP;

    -- Restore the PRODUCT table
    INSERT INTO PRODUCT(productID, nameP, description, familyP) VALUES ('AS12945S22', 'Pro 22 5l pot', '5l 22 cm stainless steel pot', 125);
    -- Add other products as needed
END $$;