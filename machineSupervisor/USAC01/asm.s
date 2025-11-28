.section .text
.global extract_data

extract_data:
    # Prologue: Configuração inicial do quadro da pilha e salvaguarda de registos
    pushq %rbp               # Salva o valor atual do base pointer (rbp) na pilha
    movq %rsp, %rbp          # Define o rbp como o novo base pointer
    subq $32, %rsp           # Reserva 32 bytes na pilha para uso local
    pushq %r14               # Salva o valor do registo %r14
    pushq %r13               # Salva o valor do registo %r13
    pushq %r12               # Salva o valor do registo %r12
    pushq %rcx               # Salva o valor do registo %rcx (onde será armazenado o valor extraído)

    # Inicialização de strings na pilha para "&unit:" e "&value:"
    movb $'&', -16(%rbp)     # Armazena o caractere '&' no endereço relativo ao quadro atual da pilha
    movb $'u', -15(%rbp)     # Armazena o caractere 'u'
    movb $'n', -14(%rbp)     # Armazena o caractere 'n'
    movb $'i', -13(%rbp)     # Armazena o caractere 'i'
    movb $'t', -12(%rbp)     # Armazena o caractere 't'
    movb $':', -11(%rbp)     # Armazena o caractere ':'
    movb $0, -10(%rbp)       # Armazena o terminador nulo '\0'

    movb $'&', -9(%rbp)      # Armazena o caractere '&'
    movb $'v', -8(%rbp)      # Armazena o caractere 'v'
    movb $'a', -7(%rbp)      # Armazena o caractere 'a'
    movb $'l', -6(%rbp)      # Armazena o caractere 'l'
    movb $'u', -5(%rbp)      # Armazena o caractere 'u'
    movb $'e', -4(%rbp)      # Armazena o caractere 'e'
    movb $':', -3(%rbp)      # Armazena o caractere ':'
    movb $0, -2(%rbp)        # Armazena o terminador nulo '\0'

    # Salvaguarda dos parâmetros de entrada
    movq %rdi, %r12          # Guarda o ponteiro para a string original (%rdi) em %r12
    movq %rsi, %r13          # Guarda o ponteiro para o token em %r13
    movq %rdx, %r14          # Guarda o ponteiro para a unidade em %r14

    # Inicialização dos valores de saída
    movl $0, (%rcx)          # Inicializa o valor (armazenado em %rcx) como 0
    movb $0, (%rdx)          # Inicializa a unidade (armazenada em %rdx) como NULL

    # Verificações iniciais para parâmetros inválidos
    testq %rdi, %rdi         # Verifica se a string de entrada é NULL
    jz error_return          # Se for NULL, salta para a rotina de erro
    testq %rsi, %rsi         # Verifica se o token é NULL
    jz error_return          # Se for NULL, salta para a rotina de erro
    cmpb $0, (%rdi)          # Verifica se a string está vazia
    je error_return          # Se estiver vazia, salta para a rotina de erro

# Pesquisa do token na string
search:
    movq %r12, %rdi          # Carrega o ponteiro para a string em %rdi
    movq %r13, %rsi          # Carrega o ponteiro para o token em %rsi
    call strstr              # Chama strstr para procurar o token na string
    testq %rax, %rax         # Verifica se strstr retornou NULL (token não encontrado)
    jz error_return          # Se não encontrou, salta para a rotina de erro

    # Verificação da posição do token encontrado
    movq %rax, %r12          # Atualiza o ponteiro para o início do token encontrado
    cmpq %rdi, %rax          # Verifica se o token está no início da string
    je process               # Se estiver no início, salta para processar
    decq %rax                # Move para o caractere anterior ao token
    cmpb $'#', (%rax)        # Verifica se o caractere anterior é '#'
    je process               # Se for '#', salta para processar

    addq $1, %r12            # Avança para o próximo caractere da string
    jmp search               # Continua a busca pelo token

# Processamento do token
process:
    movq %r12, %rdi          # Configura %rdi para apontar para o token encontrado
    leaq -16(%rbp), %rsi     # Configura %rsi para apontar para "&unit:"
    call strstr              # Procura pela substring "&unit:"
    testq %rax, %rax         # Verifica se strstr retornou NULL
    jz error_return          # Se não encontrou, salta para a rotina de erro
    jmp parse_unit           # Salta para o processamento da unidade

# Parsing da unidade
parse_unit:
    addq $6, %rax            # Avança 6 caracteres para pular "&unit:"
    movq %rax, %rdi          # Configura %rdi para apontar para a unidade
    movq %r14, %rsi          # Configura %rsi para apontar para onde armazenar a unidade
copy_loop:
    movzbl (%rdi), %edx      # Carrega o próximo caractere da string
    cmpb $'&', %dl           # Verifica se encontrou '&'
    je unit_complete         # Se encontrou '&', termina o parsing da unidade
    cmpb $'#', %dl           # Verifica se encontrou '#'
    je unit_complete         # Se encontrou '#', termina o parsing da unidade
    cmpb $0, %dl             # Verifica se chegou ao fim da string
    je error_return          # Se chegou ao fim, salta para a rotina de erro

    movb %dl, (%rsi)         # Copia o caractere atual para o destino
    incq %rdi                # Avança para o próximo caractere na string
    incq %rsi                # Avança no destino
    jmp copy_loop            # Repete o processo para o próximo caractere

unit_complete:
    movb $0, (%rsi)          # Adiciona terminador NULL para completar a unidade

    # Busca pelo valor
    movq %rax, %rdi          # Continua do ponto atual na string
    leaq -9(%rbp), %rsi      # Configura %rsi para apontar para "&value:"
    call strstr              # Procura pela substring "&value:"
    testq %rax, %rax         # Verifica se strstr retornou NULL
    jz error_return          # Se não encontrou, salta para a rotina de erro

    addq $7, %rax            # Avança 7 caracteres para pular "&value:"
    movq %rax, %rdi          # Configura %rdi para apontar para o valor
    xorl %eax, %eax          # Inicializa o acumulador do valor como 0

parse_value:
    movzbl (%rdi), %edx      # Carrega o próximo caractere da string
    cmpb $'#', %dl           # Verifica se encontrou '#'
    je value_complete        # Se encontrou '#', termina o parsing do valor
    cmpb $0, %dl             # Verifica se chegou ao fim da string
    je value_complete        # Se chegou ao fim, termina o parsing do valor

    subb $'0', %dl           # Converte o caractere ASCII para número
    cmpb $9, %dl             # Verifica se é um dígito válido
    ja error_return          # Se não for válido, salta para a rotina de erro

    imull $10, %eax          # Multiplica o acumulador por 10
    movsbl %dl, %edx         # Move o dígito convertido para %edx
    addl %edx, %eax          # Adiciona o dígito ao acumulador
    incq %rdi                # Avança para o próximo caractere
    jmp parse_value          # Repete o processo para o próximo caractere

value_complete:
    popq %rdi                # Recupera o ponteiro para o valor
    movl %eax, (%rdi)        # Armazena o valor extraído
    movl $1, %eax            # Sinaliza sucesso
    jmp cleanup              # Salta para limpar a pilha e retornar

# Caso de erro
error_return:
    popq %rdi                # Recupera o ponteiro para o valor
    xorl %eax, %eax          # Sinaliza erro (retorna 0)

# Epílogo e retorno
cleanup:
    popq %r12                # Restaura o valor de %r12
    popq %r13                # Restaura o valor de %r13
    popq %r14                # Restaura o valor de %r14
    addq $32, %rsp           # Restaura o espaço reservado na pilha
    leave                    # Restaura o quadro da pilha original
    ret                      # Retorna ao chamador
