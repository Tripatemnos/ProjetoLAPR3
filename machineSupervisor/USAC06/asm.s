.section .text
.global dequeue_value

dequeue_value:

    pushq %rbp
    movq %rsp, %rbp

    # Início da função
    movl (%rcx), %eax           #  *head em %eax
    movl (%rdx), %r11d          #  *tail em %r11d
    cmpl %eax, %r11d            # Comparar os apontadores head e tail
    je vazio                    # Se forem iguais, a fila está vazia (vazio)

    # Remover valor da fila (dequeue)
    movl (%rdi, %r11, 4), %eax  # Carregar o valor em queue[tail] para %eax
    movl %eax, (%r8)            # Armazenar o valor removido em *value (saída)

    incl %r11d                  # Incrementar o apontador tail
    cmpl %esi, %r11d            # Comparar o novo apontador tail com max_size
    jb update_tail              # Se for menor que max_size, atualizar tail normalmente

    movl $0, %r11d              # Se tail >= max_size, voltar para 0 (circular)

update_tail:
    movl %r11d, (%rdx)          # Atualizar o apontador tail em *tail
    movl $1, %eax               # Definir o valor de retorno como 1 (sucesso)
    jmp epilogue                # Saltar para o epílogo

vazio:
    movl $0, %eax               # Definir o valor de retorno como 0 (fila vazia)

epilogue:

    movq %rbp, %rsp
    popq %rbp
    ret
