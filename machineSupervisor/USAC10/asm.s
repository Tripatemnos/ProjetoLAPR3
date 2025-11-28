.global sort_array
.section .text

sort_array:
cmpl $0,%esi                # Comparar se o comprimento é zero
jle falhar                   # jump falhar se o comprimento for menor ou igual a zero

cmpb $1,%dl                  # Comparar se a ordem é crescente (1)
je ordem_crescente           # jump para ordem crescente se verdadeiro
jmp ordem_decrescente         # jump para ordem decrescente se falso

ordem_crescente:
movl $0,%r11d                # Inicializar índice do primeiro loop

primeiro_loop_ascending:
cmpl %esi,%r11d              # Comparar se o índice atingiu o comprimento
jge fim                      # jump para o fim se o loop estiver completo

movl %r11d, %r9d             # Definir o índice do loop interno para o índice do loop externo

segundo_loop_ascending:
movl %esi,%eax               # Definir eax para o comprimento
subl $1,%eax                 # Subtrair 1 de eax
subl %r11d,%eax              # Subtrair o índice do loop externo de eax
cmpl %eax,%r9d               # Comparar se o índice interno é maior que eax
jge incremento_primeiro_loop     # Saltar para incrementar o primeiro loop se verdadeiro

movl (%rdi, %r9, 4),%ecx     # Carregar o elemento no índice interno em ecx
movl 4(%rdi, %r9, 4),%edx    # Carregar o próximo elemento em edx

cmpl %ecx,%edx               # Comparar se o primeiro elemento é maior que o segundo
jge skip_ascending           # jump a troca se não for

movl %edx,(%rdi, %r9, 4)     # Trocar os elementos
movl %ecx, 4(%rdi, %r9, 4)

skip_ascending:
incl %r9d                     # Incrementar o índice do loop interno
jmp segundo_loop_ascending     # jump para a próxima iteração do loop interno

incremento_primeiro_loop:
incl %r11d                    # Incrementar o índice do loop externo
jmp primeiro_loop_ascending      # jump para a próxima iteração do loop externo

ordem_decrescente:
movl $0,%r11d                 # Inicializar o índice do primeiro loop para ordem decrescente

primeiro_loop_descending:
cmpl %esi,%r11d               # Comparar se o índice atingiu o comprimento
jge fim                       # jump para fim se o loop estiver completo

movl $0, %r9d                 # Inicializar o índice do loop interno

segundo_loop_descending:
movl %esi,%eax                # Definir eax para o comprimento
subl $1,%eax                  # Subtrair 1 de eax
subl %r11d,%eax               # Subtrair o índice do loop externo de eax
cmpl %eax,%r9d                # Comparar se o índice interno é igual a eax
je incremento_primeiro_loop_descending  # Saltar para incrementar o primeiro loop se igual

movl (%rdi, %r9, 4),%ecx      # Carregar o elemento no índice interno em ecx
movl 4(%rdi, %r9, 4),%edx     # Carregar o próximo elemento em edx

cmpl %ecx,%edx                # Comparar se o primeiro elemento é menor que o segundo
jle skip_descending           # jump a troca se não for

movl %edx,(%rdi, %r9, 4)      # Trocar os elementos
movl %ecx, 4(%rdi, %r9, 4)

skip_descending:
incl %r9d                     # Incrementar o índice do loop interno
jmp segundo_loop_descending    # jump para a próxima iteração do loop interno

incremento_primeiro_loop_descending:
incl %r11d                    # Incrementar o índice do loop externo
jmp primeiro_loop_descending     # jump para a próxima iteração do loop externo

falhar:
movl $0,%eax                  # Definir valor de retorno como 0 (falha)
ret

fim:
movl $1,%eax                  # Definir valor de retorno como 1 (sucesso)
ret

.section .text
.global median
median:
    pushq %rbp                # Guardar o ponteiro de base
    movq %rsp, %rbp           # Definir ponteiro de base para o ponteiro de pilha atual

    # Guardar os registos
    pushq %rbx
    pushq %r12
    pushq %r13
    pushq %r14

    # Guardar parâmetros
    movq %rdi, %r12           # Ponteiro para o array
    movl %esi, %r13d          # Comprimento
    movq %rdx, %r14           # Ponteiro para o resultado

    # Verificar se o array está vazio
    testl %r13d, %r13d        # Testar se o comprimento é zero
    jle falha                 # jump para falha se o comprimento for zero ou menor

    # Chamar a função sort_array
    movq %r12, %rdi           # Passar ponteiro do array para sort_array
    movl %r13d, %esi          # Passar comprimento para sort_array
    call sort_array           # Chamar a função sort_array

    # Verificar o resultado da ordenação
    testl %eax, %eax          # Testar se a ordenação foi bem-sucedida
    jz falha                  # jump para falha se a ordenação falhou

    # Obter o índice do elemento do meio
    movl %r13d, %ebx          # Definir comprimento em ebx
    shrl $1, %ebx             # Dividir o comprimento por 2

    # Verificar se o comprimento é ímpar
    testl $1, %r13d           # Testar se o comprimento é ímpar
    jnz comprimento_impar     # Saltar para o caso de comprimento ímpar se verdadeiro

    # Comprimento par - média dos dois elementos do meio
    decl %ebx                 # Obter o índice do primeiro elemento do meio (comprimento/2 - 1)
    movl (%r12, %rbx, 4), %eax    # Obter o primeiro elemento do meio
    incl %ebx                 # Obter o índice do segundo elemento do meio (comprimento/2)
    movl (%r12, %rbx, 4), %edx    # Obter o segundo elemento do meio
    addl %edx, %eax           # Somar o segundo elemento do meio

    # Lidar corretamente com números negativos para a divisão
    testl %eax, %eax          # Testar se a soma é negativa
    jns soma_positiva         # Saltar se a soma for positiva

    # Para soma negativa, subtrair 1 antes de dividir para arredondar para o infinito negativo
    subl $1, %eax

soma_positiva:
    sarl $1, %eax             # Dividir por 2
    movl %eax, (%r14)         # Armazenar o resultado no ponteiro de resultado
    jmp sucesso

comprimento_impar:
    # Comprimento ímpar - basta pegar o elemento do meio
    movl (%r12, %rbx, 4), %eax    # Obter o elemento do meio
    movl %eax, (%r14)         # Armazenar o resultado no ponteiro de resultado

sucesso:
    movl $1, %eax             # Definir valor de retorno como 1 (sucesso)
    jmp limpar

falha:
    xorl %eax, %eax           # Definir valor de retorno como 0 (falha)
    movl $-1, (%r14)          # Armazenar -1 como resultado

limpar:
    # Restaurar os registos
    popq %r14
    popq %r13
    popq %r12
    popq %rbx

    movq %rbp, %rsp           # Restaurar o ponteiro de pilha
    popq %rbp                 # Restaurar o ponteiro de base
    ret
