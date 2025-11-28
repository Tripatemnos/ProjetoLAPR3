CREATE OR REPLACE FUNCTION register_workstation_func (
    ws_idw IN NUMBER,
    wt_idw IN VARCHAR2,
    name_w IN VARCHAR2,
    description IN VARCHAR2
) RETURN VARCHAR2 AS
    v_ws_exists NUMBER := 0;
BEGIN
    -- Verificar se a estação de trabalho já existe
SELECT COUNT(*)
INTO v_ws_exists
FROM WORKSTATION
WHERE wsIDW = ws_idw;

IF v_ws_exists > 0 THEN
        RETURN 'Erro: Estação de Trabalho já existe.';
END IF;

    -- Inserir nova estação
INSERT INTO WORKSTATION (wsIDW, wtIDW, nameW, description)
VALUES (ws_idw, wt_idw, name_w, description);

RETURN 'Estação de trabalho registrada com sucesso.';
EXCEPTION
    WHEN OTHERS THEN
        RETURN 'Erro: ' || SQLERRM;
END;
/
DECLARE
result_message VARCHAR2(200);
BEGIN
    -- Registrar uma nova estação
    result_message := register_workstation_func(2, 'WT99', 'Workstation 2', 'Description of Workstation 2');
    DBMS_OUTPUT.PUT_LINE('Resultado: ' || result_message);

    -- Verificar se uma estação já existe
    result_message := register_workstation_func(9875, 'A4578', 'Press 01', '220-630t cold forging press');
    DBMS_OUTPUT.PUT_LINE('Resultado: ' || result_message);
END;
/
