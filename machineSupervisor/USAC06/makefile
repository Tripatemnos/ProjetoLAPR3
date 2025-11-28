usac06: asm.o main.o
		gcc asm.o main.o -z noexecstack -fno-pie -o usac06

asm.o: asm.s
		gcc -g -Wall -Wextra -fanalyzer -c asm.s -o asm.o

main.o: main.c
		gcc -g -Wall -Wextra -fanalyzer -c main.c -o main.o

clean:
		rm -f *.o usac06

run: usac06
		./usac06
