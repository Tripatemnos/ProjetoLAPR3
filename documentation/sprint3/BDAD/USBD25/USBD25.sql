CREATE OR REPLACE FUNCTION GetProductOperations(productID IN VARCHAR2)
RETURN SYS_REFCURSOR
IS
    operationsCursor SYS_REFCURSOR;
BEGIN
OPEN operationsCursor FOR
SELECT
    o.opID AS operationID,
    o.descriptionOP AS operationDescription,
    o.maxExecTime AS executionTime,
    bp.PartpartID AS inputPartID,
    p1.descriptionPart AS inputPartDescription,
    pt.ProductidProduct AS outputPartID,
    p2.nameP AS outputProductDescription
FROM BOO pt
         INNER JOIN Operation o ON pt.OperationopID = o.opID
         LEFT JOIN BOOParts bp ON pt.booId = bp.BOObooId
         LEFT JOIN Part p1 ON bp.PartpartID = p1.partID
         LEFT JOIN Product p2 ON pt.ProductidProduct = p2.idProduct
WHERE pt.ProductidProduct = productID
ORDER BY o.opID;

RETURN operationsCursor;
END;
/
--teste

DECLARE
operationsCursor SYS_REFCURSOR;
    v_operationID NUMBER;
    v_operationDescription VARCHAR2(255);
    v_executionTime VARCHAR2(8);
    v_inputPartID VARCHAR2(255);
    v_inputPartDescription VARCHAR2(255);
    v_outputPartID VARCHAR2(255);
    v_outputProductDescription VARCHAR2(255);
BEGIN
    operationsCursor := GetProductOperations('AS12946S20');

    DBMS_OUTPUT.PUT_LINE(
        RPAD('Operation ID', 15) || RPAD('Operation Description', 40) ||
        RPAD('Exec Time', 15) || RPAD('Input Part ID', 20) ||
        RPAD('Input Description', 40) || RPAD('Output Product ID', 20) ||
        'Output Description'
    );
    DBMS_OUTPUT.PUT_LINE(
        RPAD('-', 150, '-')
    );

    LOOP
FETCH operationsCursor INTO
            v_operationID,
            v_operationDescription,
            v_executionTime,
            v_inputPartID,
            v_inputPartDescription,
            v_outputPartID,
            v_outputProductDescription;

        EXIT WHEN operationsCursor%NOTFOUND;

        DBMS_OUTPUT.PUT_LINE(
            RPAD(v_operationID, 15) || RPAD(v_operationDescription, 40) ||
            RPAD(v_executionTime, 15) || RPAD(v_inputPartID, 20) ||
            RPAD(v_inputPartDescription, 40) || RPAD(v_outputPartID, 20) ||
            v_outputProductDescription
        );
END LOOP;

CLOSE operationsCursor;
END;
/

