.section .data

.section .text
.global get_number_binary        # int get_number_binary(int n, char* bits)

get_number_binary:
    # Prólogo
    pushq %rbp
    movq %rsp, %rbp

    # Argumentos:
    # %edi = n     (input de um integer, o número a processar)
    # %rsi = bits  (apontador para um array de chars de tamanho 5)

    # Verificar se n é negativo ou maior que 31
    movl %edi, %eax              # Carrega n em %eax
    testl %eax, %eax             # Verifica se n é negativo
    js handle_error              # Salta para handle_error se n é negativo

    cmpl $31, %eax               # Verifica se n é maior que 31
    jg handle_error              # Salta para handle_error se n é maior que 31

     movl $0, %ecx               # Inicializa o índice a 0

process_bits:
    movl %eax, %edx              # Move n para %edx
    andl $1, %edx                # Faz a operação AND com 1 para obter o bit menos significativo
    movb %dl, (%rsi, %rcx, 1)    # Guarda o bit no array bits
    shrl %eax                    # Desloca n para a direita
    addl $1, %ecx                # Incrementa o índice
    cmpl $5, %ecx                # Verifica se já foram processados 5 bits
    jl process_bits              # Se não, continua a processar os bits

    # Retorna valor de sucesso (1)
    movl $1, %eax                # Define o valor de retorno como 1
    jmp end                      # Salta para o fim da função

handle_error:
    movl $0, %eax                # Define o valor de retorno como 0

end:
    # Epílogo
    movq %rbp, %rsp
    popq %rbp
    ret                          # Retorna
