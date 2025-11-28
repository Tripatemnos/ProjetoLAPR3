.section .text
    .global extract_data

extract_data:
    pushq %rbx             # Salva registradores usados
    pushq %r12

    # Inicializa variáveis
    movq %rdi, %rbx        # %rbx = str (ponteiro para a string de entrada)
    movq %rsi, %r12        # %r12 = field_index (índice do campo)
    movq %rdx, %r8         # %r8 = output (buffer de saída)
    xorq %r9, %r9          # %r9 = índice atual do campo (contador)
    movl $0, %eax          # Retorna 0 (falha) por padrão

    # Percorrer a string até encontrar o campo desejado
find_field:
    movb (%rbx), %al       # Carrega o caractere atual
    test %al, %al          # Verifica se é o final da string
    je not_found           # Se for o final, campo não encontrado

    cmpq %r9, %r12         # Verifica se o índice atual é o desejado
    jne skip_field         # Se não for, pule para o próximo campo

    # Copiar o campo para o buffer de saída
copy_field:
    movb (%rbx), %al       # Carrega o caractere atual
    test %al, %al          # Verifica se é o final da string
    je field_extracted     # Final da string, terminou de copiar
    cmpb $';', %al         # Verifica se é delimitador ';'
    je field_extracted     # Se for ';', terminou de copiar

    stosb                  # Armazena no buffer de saída
    incq %rbx              # Avança na string
    jmp copy_field

field_extracted:
    movb $0, (%r8)         # Adiciona '\0' no final do buffer
    movl $1, %eax          # Retorna 1 (sucesso)
    popq %r12              # Restaura %r12
    popq %rbx              # Restaura %rbx
    ret

skip_field:
    movb (%rbx), %al       # Carrega o caractere atual
    cmpb $';', %al         # Verifica se é delimitador ';'
    je increment_index     # Se for, incrementa o índice
    test %al, %al          # Verifica se é o final da string
    je not_found           # Se for, campo não encontrado
    incq %rbx              # Avança na string
    jmp skip_field

increment_index:
    incq %r9               # Incrementa o índice do campo atual
    incq %rbx              # Avança na string
    jmp find_field

not_found:
    xor %eax, %eax         # Retorna 0 (falha)
    popq %r12              # Restaura %r12
    popq %rbx              # Restaura %rbx
    ret


.section .note.GNU-stack,"",@progbits
