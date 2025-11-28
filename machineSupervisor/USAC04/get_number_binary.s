.section .text
.global get_number_binary

get_number_binary:
    # Parâmetros:
    # rdi -> n (número em base 10)
    # rsi -> ponteiro para bits (saída)

    # Verificar se n está fora do intervalo [0, 31]
    cmp $0, %edi           # Verifica se n >= 0
    jl erro                # Se n < 0, pula para erro
    cmp $31, %edi          # Verifica se n <= 31
    jg erro                # Se n > 31, pula para erro

    # Loop para preencher cada posição de bits com o bit correto de n
    mov $0, %ecx           # Inicializa o contador para o array bits

conversao:
    mov %edi, %eax         # Copia o valor de n para eax
    and $1, %eax           # Extrai o bit menos significativo de eax
    movb %al, (%rsi,%rcx)  # Armazena o bit extraído em bits[ecx]
    shr $1, %edi           # Desloca n para a direita (próximo bit)
    inc %ecx               # Incrementa o contador para a próxima posição de bits
    cmp $5, %ecx           # Verifica se já temos 5 bits
    jne conversao          # Repetir enquanto não completarmos 5 bits

    # Retornar 1 para indicar sucesso
    mov $1, %eax
    ret

erro:
    # Retornar 0 em caso de erro
    mov $0, %eax
    ret
