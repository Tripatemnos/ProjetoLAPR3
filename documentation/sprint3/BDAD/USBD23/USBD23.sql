CREATE OR REPLACE TRIGGER trg_check_execution_time
BEFORE INSERT OR UPDATE ON Operation
FOR EACH ROW
DECLARE
    max_exec_time INTERVAL DAY TO SECOND;
    new_exec_time INTERVAL DAY TO SECOND;
BEGIN
    -- Obtenha o tempo máximo de execução para os tipos de estação de trabalho associados à operação
    SELECT MAX(w.execTime) INTO max_exec_time
    FROM Workstation w
    JOIN WorkstationTypesOP wto ON w.wtID = wto.wtID
    WHERE wto.opID = :NEW.opID;

    -- Converta o maxExecTime da nova operação para um intervalo
    new_exec_time := TO_DSINTERVAL('0 ' || SUBSTR(:NEW.maxExecTime, 1, 2) || ':' || SUBSTR(:NEW.maxExecTime, 4, 2) || ':' || SUBSTR(:NEW.maxExecTime, 7, 2));

    -- Verifique se o maxExecTime da nova operação excede o tempo máximo de execução
    IF new_exec_time > max_exec_time THEN
        RAISE_APPLICATION_ERROR(-20001, 'The expected execution time of the operation exceeds the maximum execution time of the workstation types where it may be run.');
    END IF;
END;
/
-- Cenário 5: Inserir uma operação sem estações de trabalho associadas.
BEGIN
    INSERT INTO Operation(opID, descriptionOP, maxExecTime) VALUES (5692, 'Test Operation 3', '00:20:00');
    DBMS_OUTPUT.PUT_LINE('Cenário 5: Sucesso');
EXCEPTION
    WHEN OTHERS THEN
        DBMS_OUTPUT.PUT_LINE('Cenário 5: Falha - ' || SQLERRM);
END;
/

-- Cenário 1: Inserir uma operação com um tempo de execução esperado que não excede o tempo máximo de execução das estações de trabalho associadas.
BEGIN
    INSERT INTO Operation(opID, descriptionOP, maxExecTime) VALUES (5690, 'Test Operation 1', '00:20:00');
    DBMS_OUTPUT.PUT_LINE('Cenário 1: Sucesso');
EXCEPTION
    WHEN OTHERS THEN
        DBMS_OUTPUT.PUT_LINE('Cenário 1: Falha - ' || SQLERRM);
END;
/

-- Cenário 2: Inserir uma operação com um tempo de execução esperado que excede o tempo máximo de execução das estações de trabalho associadas.
BEGIN
    INSERT INTO Operation(opID, descriptionOP, maxExecTime) VALUES (5691, 'Test Operation 2', '01:30:00');
    DBMS_OUTPUT.PUT_LINE('Cenário 2: Sucesso');
EXCEPTION
    WHEN OTHERS THEN
        DBMS_OUTPUT.PUT_LINE('Cenário 2: Falha - ' || SQLERRM);
END;
/