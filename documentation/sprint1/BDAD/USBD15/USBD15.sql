CREATE OR REPLACE PROCEDURE register_workstation_proc (
    ws_idw IN NUMBER,
    wt_idw IN VARCHAR2,
    name_w IN VARCHAR2,
    description IN VARCHAR2
) AS
    v_exists NUMBER := 0;
    v_ws_exists NUMBER := 0;
BEGIN
    -- Verificar se o tipo de estação existe
    SELECT COUNT(*)
    INTO v_exists
    FROM WORKSTATIONTYPE
    WHERE wtID = wt_idw;

    IF v_exists = 0 THEN
        RAISE_APPLICATION_ERROR(-20001, 'Erro: Tipo de Estação de Trabalho não existe.');
    END IF;

    -- Verificar se a estação de trabalho já existe
    SELECT COUNT(*)
    INTO v_ws_exists
    FROM WORKSTATION
    WHERE wsIDW = ws_idw;

    IF v_ws_exists > 0 THEN
        RAISE_APPLICATION_ERROR(-20002, 'Erro: Estação de Trabalho já existe.');
    END IF;

    -- Inserir nova estação
    INSERT INTO WORKSTATION (wsIDW, wtIDW, nameW, description)
    VALUES (ws_idw, wt_idw, name_w, description);

    DBMS_OUTPUT.PUT_LINE('Estação de trabalho registrada com sucesso.');
EXCEPTION
    WHEN OTHERS THEN
        DBMS_OUTPUT.PUT_LINE('Erro: ' || SQLERRM);
END;
/



