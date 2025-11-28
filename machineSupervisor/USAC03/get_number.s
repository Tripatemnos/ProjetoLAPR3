.global get_number   # Tornar a função 'get_number' acessível globalmente
.text                     # Segmento de código (instruções)

get_number:
    # Prólogo
    pushq   %rbp                # Salvar o valor atual do registrador base
    movq    %rsp, %rbp          # Ajustar o registrador base para o valor do ponteiro de pilha

    # Preservar registradores salvos pelo callee
    pushq   %r8                 # Salvar o registrador %r8
    pushq   %r9                 # Salvar o registrador %r9
    pushq   %r10                # Salvar o registrador %r10
    pushq   %r11                # Salvar o registrador %r11
    pushq   %r12                # Salvar o registrador %r12

    # Inicializar ponteiros
    movq    %rdi, %r8           # Copiar o ponteiro da string (str) para %r8
    movq    %rsi, %r9           # Copiar o ponteiro de saída (n) para %r9

    # Remover qualquer inicialização de *n aqui
    # Não escrever em (%r9) neste ponto

    # Preservar valores sentinelas
    movq    %r9, %r10           # Copiar o ponteiro para vec_out[1] em %r10
    movl    $-1, -4(%r10)       # Definir vec_out[0] como -1
    movl    $-1, 4(%r10)        # Definir vec_out[2] como -1

.Skip_Whitespace_Start:
    movb    (%r8), %al          # Carregar o caractere atual da string em %al
    cmpb    $0, %al             # Comparar o caractere com nulo (fim da string)
    je      .Failure_Return     # Se fim da string, pular para falha

    cmpb    $32, %al            # Comparar com espaço
    je      .Increment_Pointer  # Se for espaço, avançar o ponteiro
    cmpb    $9, %al             # Comparar com tabulação
    je      .Increment_Pointer  # Se for tabulação, avançar o ponteiro
    cmpb    $10, %al            # Comparar com nova linha
    je      .Increment_Pointer  # Se for nova linha, avançar o ponteiro
    jmp     .Check_Symbol       # Caso contrário, verificar o sinal

.Increment_Pointer:
    incq    %r8                 # Avançar o ponteiro da string
    jmp     .Skip_Whitespace_Start  # Continuar ignorando espaços em branco iniciais

.Check_Symbol:
    movb    (%r8), %al          # Carregar o próximo caractere da string
    cmpb    $'-', %al           # Comparar com '-'
    je      .Process_Negative     # Falha se for sinal negativo
    cmpb    $'+', %al           # Comparar com '+'
    je      .Increment_Pointer  # Se for '+', avançar o ponteiro
    jmp     .Validate_Digit     # Caso contrário, verificar se é um dígito

.Process_Negative:
    # O valor de %r11d já foi zerado anteriormente (val = 0)
    incq    %r8                  # Avançar o ponteiro para o próximo caractere
    neg     %r11d                # Negar o valor de %r11d (val = -val)
    jmp     .Validate_Digit      # Continuar processando os dígitos

.Validate_Digit:
    movb    (%r8), %al          # Carregar o próximo caractere
    cmpb    $0, %al             # Verificar se é o fim da string
    je      .Failure_Return     # Se fim da string, falha

    # Verificar se é um dígito '0'..'9'
    cmpb    $'0', %al           # Verificar se o caractere é menor que '0'
    jb      .Failure_Return     # Se for menor, falha
    cmpb    $'9', %al           # Verificar se o caractere é maior que '9'
    ja      .Failure_Return     # Se for maior, falha

    # Inicializar val = 0
    xorl    %r11d, %r11d        # Inicializar o valor %r11d como 0 (val = 0)

.Process_Digits:
.Process_Digit_Loop:
    movzbl  (%r8), %eax         # Carregar o byte atual e estender para 32 bits em %eax
    subl    $'0', %eax          # Converter o caractere para um dígito numérico

    # val = val * 10 + digit
    imull   $10, %r11d, %r11d   # Multiplicar o valor atual por 10
    addl    %eax, %r11d         # Adicionar o dígito ao valor

    incq    %r8                 # Avançar o ponteiro para o próximo caractere

    movb    (%r8), %al          # Carregar o próximo caractere

    # Verificar se é um dígito
    cmpb    $'0', %al           # Verificar se é menor que '0'
    jb      .Post_Digits        # Se for, finalizar dígitos
    cmpb    $'9', %al           # Verificar se é maior que '9'
    ja      .Post_Digits        # Se for, finalizar dígitos
    jmp     .Process_Digit_Loop # Continuar o loop para processar dígitos

.Post_Digits:
    # Ignorar espaços em branco finais
.Skip_Whitespace_End:
    movb    (%r8), %al          # Carregar o caractere atual
    cmpb    $0, %al             # Verificar se é o fim da string
    je      .Success_Return     # Se fim da string, sucesso

    cmpb    $32, %al            # Verificar se é espaço
    je      .Advance_End_Pointer  # Avançar se for espaço
    cmpb    $9, %al             # Verificar se é tabulação
    je      .Advance_End_Pointer  # Avançar se for tabulação
    cmpb    $10, %al            # Verificar se é nova linha
    je      .Advance_End_Pointer  # Avançar se for nova linha
    # Se caractere não for espaço em branco, falha
    jmp     .Failure_Return     # Falha se caractere inválido for encontrado

.Advance_End_Pointer:
    incq    %r8                 # Avançar o ponteiro
    jmp     .Skip_Whitespace_End  # Continuar ignorando espaços em branco finais

.Success_Return:
    # Armazenar valor em *n
    movl    %r11d, (%r9)        # Armazenar o valor final em *n

    # Sucesso
    movl    $1, %eax            # Definir o código de retorno como sucesso (1)
    jmp     .Restore_And_Exit   # Finalizar com sucesso

.Failure_Return:
    # Falha, retornar 0
    movl    $0, %eax            # Definir o código de retorno como falha (0)
    # Não modificar *n aqui

.Restore_And_Exit:
    # Restaurar registradores salvos pelo callee
    popq    %r12                # Restaurar o valor original de %r12
    popq    %r11                # Restaurar o valor original de %r11
    popq    %r10                # Restaurar o valor original de %r10
    popq    %r9                 # Restaurar o valor original de %r9
    popq    %r8                 # Restaurar o valor original de %r8

    # Epílogo
    leave                       # Restaurar os valores originais de %rbp e %rsp
    ret

.section .note.GNU-stack,"",@progbits
