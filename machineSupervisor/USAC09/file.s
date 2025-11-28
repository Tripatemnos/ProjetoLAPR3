.section .text
	.global sort_array


sort_array:

 movl $0, %eax

 cmpl $0, %esi                    #Se n < 2, nada para ordenar
 jle end0

 movl $0, %ecx                    #inicializar indice
 subl $1, %esi

 cmpb $1, %dl                     #se order = 1, ciclo1
 je cicle1

 jmp cicle0                         #se order != 1, logo order = 0, ciclo0

cicle1:

 cmp %ecx, %esi                     #se indice = n, acaba
 je end1

 movl (%rdi, %rcx, 4), %r10d
 movl 4(%rdi, %rcx, 4), %r11d

 incl %ecx                           #incrementar indice

 cmpl %r10d, %r11d                     #comparar vi com vi+1 (para ordem crescente)
 jg cicle1                           #se estiver na ordem certa, continuar

 #Se não estiver na ordem certa, trocar elementos
 movl %r10d, (%rdi, %rcx, 4)
 movl %r11d, -4(%rdi, %rcx, 4)

 movl $0, %ecx                        # Reiniciar a verificação desde o início
 jmp cicle1

cicle0:

 cmp %ecx, %esi
 jle end1

 movl (%rdi, %rcx, 4), %r10d
 movl 4(%rdi, %rcx, 4), %r11d

 incl %ecx

 cmpl %r10d, %r11d                     #comparar vi com vi+1 (para ordem crescente)
 jl cicle0                          #se estiver na ordem certa, continuar

 #Se não estiver na ordem certa, trocar elementos
 movl %r10d, (%rdi, %rcx, 4)
 movl %r11d, -4(%rdi, %rcx, 4)

 movl $0, %ecx                        # Reiniciar a verificação desde o início
 jmp cicle0

end1:

 movl $1, %eax

 ret

end0:

 ret