.section .text
 .global enqueue_value

enqueue_value:

	movl (%rcx), %r10d
    cmpl %r10d, (%rdx)      #if tail > head, buffer full
    jl not_full

full:

	movl (%rdx), %r10d

    movl %r8d, (%rdi, %r10, 4)         #change buffer elements

    jmp end1

not_full:

	movl (%rcx), %r10d

    movl %r8d, (%rdi, %r10, 4)         #change again

    incl (%rcx)
    cmpl %esi, (%rcx)
    jge post_full             #if head > buffer size, update head and tail

end0:

	movl $0, %eax

	ret

post_full:

	movl $0, (%rcx)      #
	incl (%rdx)          #atualizar head e tail

end1:

	movl $1, %eax

	ret