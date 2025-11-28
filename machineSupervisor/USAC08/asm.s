.section .text
    .global move_n_to_array
move_n_to_array:
    # Parâmetros:  %rdi = buffer  %esi =  (length)  %rdx =  (tail pointer) %rcx = (head pointer %r8d = n (quantidade de elementos a copiar) %r9 = array de destino

    # Calcular o número de elementos disponíveis
    movl (%rcx), %eax           # Carregar o valor de head em %eax
    subl (%rdx), %eax           # %eax = head - tail
    addl %esi, %eax             # %eax = head - tail + comprimento

    # Ajustar se o resultado for maior ou igual ao comprimento
    cmpl %esi, %eax             # Comparar com o comprimento
    jb no_adjustment            # Se for menor que o comprimento, saltar para no_adjustment
    subl %esi, %eax             # Subtrair o comprimento para obter a contagem correta

no_adjustment:
    # Verificar se há elementos suficientes
    cmpl %r8d, %eax             # Comparar disponíveis com o número solicitado (n)
    jl not_enough_elements      # Se não houver suficientes, retornar falha

    # Verificar se n é zero
    cmpl $0, %r8d
    je success                  # Se n=0, retornar sucesso

    # Inicializar o contador e obter a posição inicial
    movl (%rdx), %r10d          # Obter a posição atual de tail
    xorl %eax, %eax             # Inicializar o contador a 0

copy_loop:
    # Copiar elemento do buffer para o array
    movl (%rdi,%r10,4), %r11d   # Carregar de buffer[tail]
    movl %r11d, (%r9,%rax,4)    # Armazenar em array[contador]

    # Atualizar a posição de tail
    incl %r10d                  # Incrementar tail
    cmpl %esi, %r10d            # Comparar com o comprimento
    jne no_wrap                 # Se não atingir o comprimento, não fazer wrap
    xorl %r10d, %r10d           # Reiniciar tail para 0 se atingir o comprimento

no_wrap:
    # Atualizar o contador e verificar se terminou
    incl %eax                   # Incrementar o contador
    cmpl %r8d, %eax             # Comparar com n
    jl copy_loop                # Se não terminar, continuar o loop

    # Atualizar o ponteiro de tail
    movl %r10d, (%rdx)          # Armazenar a nova posição de tail

success:
    movl $1, %eax               # Retornar sucesso
    ret

not_enough_elements:
    xorl %eax, %eax             # Retornar 0 para falha
    ret
