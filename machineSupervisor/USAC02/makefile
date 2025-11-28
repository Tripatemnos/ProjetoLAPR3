prog: main.o file.o
	gcc main.o file.o -z noexecstack -o prog

main.o: main.c asm.h
	gcc -g -Wall -Wextra -fanalyzer -c main.c -o main.o

file.o: asm.s asm.h
	gcc -g -Wall -Wextra -fanalyzer -c asm.s -o file.o

clean:
	rm -f ∗.o prog

run: prog
	./prog
