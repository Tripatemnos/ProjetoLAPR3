.global format_command
.text
format_command:
    pushq %rbp                # Salva o valor atual do ponteiro de base
    movq %rsp, %rbp           # Configura o ponteiro de base para o topo da pilha
    subq $128, %rsp           # Aloca espaço na pilha para variáveis locais

    movq %rdi, -8(%rbp)       # Armazena o argumento 'op' na pilha
    movq %rsi, -16(%rbp)      # Armazena o argumento 'n' na pilha
    movq %rdx, -24(%rbp)      # Armazena o argumento 'cmd' na pilha

    movq -8(%rbp), %rax       # Carrega 'op' em %rax
    movq %rax, -88(%rbp)      # Armazena 'op' em uma variável local
    movq -16(%rbp), %rax      # Carrega 'n' em %rax
    movq %rax, -80(%rbp)      # Armazena 'n' em uma variável local
    movq -24(%rbp), %rax      # Carrega 'cmd' em %rax
    movq %rax, -96(%rbp)      # Armazena 'cmd' em uma variável local

    lea -40(%rbp), %rdi       # Configura destino para cópia de string
    movq -88(%rbp), %rsi      # Configura origem como 'op'

string_transfer:
transfer_loop:
    movb (%rsi), %al          # Lê um byte da origem
    movb %al, (%rdi)          # Escreve o byte no destino
    cmpb $0, %al              # Verifica o final da string
    je transfer_done          # Sai do loop se for o fim
    incq %rsi                 # Incrementa o ponteiro de origem
    incq %rdi                 # Incrementa o ponteiro de destino
    jmp transfer_loop         # Continua o loop

transfer_done:
    lea -40(%rbp), %rdi       # Configura o ponteiro de leitura para o início da string copiada
    movq %rdi, %rsi           # Aponta para a string a ser manipulada
    movq %rdi, %rdx           # Inicializa destino para remoção de espaços em branco

remove_spaces:
remove_start:
    movb (%rsi), %al          # Lê o próximo byte
    cmpb $0, %al              # Verifica o fim da string
    je remove_end_spaces      # Sai se for o fim
    cmpb $' ', %al            # Verifica se é um espaço
    jne remove_copy           # Sai do loop inicial se não for espaço
    incq %rsi                 # Avança para o próximo caractere
    jmp remove_start          # Continua verificando

remove_copy:
remove_copy_loop:
    movb (%rsi), %al          # Lê o próximo caractere
    cmpb $0, %al              # Verifica o fim da string
    je remove_end_spaces      # Sai se for o fim
    movb %al, (%rdx)          # Copia o caractere para o destino
    incq %rsi                 # Incrementa o ponteiro de origem
    incq %rdx                 # Incrementa o ponteiro de destino
    jmp remove_copy_loop      # Continua o loop

remove_end_spaces:
    movb $0, (%rdx)           # Adiciona terminador nulo
    decq %rdx

remove_end:
    cmpq %rdi, %rdx           # Verifica se o ponteiro chegou ao início
    jl remove_done            # Sai se chegou
    movb (%rdx), %al          # Lê o caractere atual
    cmpb $' ', %al            # Verifica se é um espaço
    jne remove_done           # Sai se não for espaço
    movb $0, (%rdx)           # Substitui por terminador nulo
    decq %rdx                 # Move para o próximo caractere
    jmp remove_end            # Continua verificando
remove_done:

    movb -40(%rbp), %al       # Verifica se a string está vazia
    cmpb $0, %al
    je failure_return

    lea -40(%rbp), %rdi       # Prepara a string para conversão em maiúsculas
    movq %rdi, %rsi

convert_uppercase:
uppercase_loop:
    movb (%rsi), %al          # Lê o caractere atual
    cmpb $0, %al              # Verifica o fim da string
    je uppercase_done
    cmpb $'a', %al            # Verifica se está na faixa de letras minúsculas
    jb uppercase_next
    cmpb $'z', %al
    ja uppercase_next
    subb $32, %al             # Converte para maiúscula
    movb %al, (%rsi)          # Escreve o caractere convertido

uppercase_next:
    incq %rsi                 # Move para o próximo caractere
    jmp uppercase_loop        # Continua o loop
uppercase_done:

verify_operation:
    lea -40(%rbp), %rsi       # String do comando
    movq %rsi, %rdi           # Ponteiro da string
    call strlen               # Obtém o comprimento do comando
    movq %rax, %r9            # Salva o comprimento em %r9

    cmpq $2, %r9              # Verifica se o comando é "ON"
    jne check_turn_off
    movb -40(%rbp), %al       # Primeiro caractere
    cmpb $'O', %al
    jne check_turn_off
    movb -39(%rbp), %al       # Segundo caractere
    cmpb $'N', %al
    jne check_turn_off
    jmp operation_valid

check_turn_off:
    cmpq $3, %r9              # Verifica se é "OFF"
    jne check_command
    movb -40(%rbp), %al
    cmpb $'O', %al
    jne check_command
    movb -39(%rbp), %al
    cmpb $'F', %al
    jne check_command
    movb -38(%rbp), %al
    cmpb $'F', %al
    jne check_command
    jmp operation_valid

check_command:
    cmpq $3, %r9              # Verifica se é "CMD"
    jne check_operate
    movb -40(%rbp), %al
    cmpb $'C', %al
    jne check_operate
    movb -39(%rbp), %al
    cmpb $'M', %al
    jne check_operate
    movb -38(%rbp), %al
    cmpb $'D', %al
    jne check_operate
    jmp operation_valid

check_operate:
    cmpq $2, %r9              # Verifica se é "OP"
    jne operation_invalid
    movb -40(%rbp), %al
    cmpb $'O', %al
    jne operation_invalid
    movb -39(%rbp), %al
    cmpb $'P', %al
    jne operation_invalid
    jmp operation_valid

operation_invalid:
    jmp failure_return

operation_valid:
    lea -40(%rbp), %rsi
    movq -96(%rbp), %rdi

copy_result:
    movb (%rsi), %al
    movb %al, (%rdi)
    cmpb $0, %al
    je finalize_copy
    incq %rsi
    incq %rdi
    jmp copy_result
finalize_copy:

    movb $',', (%rdi)
    incq %rdi
    movq %rdi,
