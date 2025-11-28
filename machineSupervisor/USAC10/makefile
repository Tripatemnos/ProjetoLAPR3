usac10:  asm.o main.o
		gcc  asm.o main.o -z noexecstack -no-pie -o usac10

#sort_array.o: sort_array.s
#		gcc -g -Wall -Wextra -fanalyzer -c sort_array.s -o sort_array.o

asm.o: asm.s
		gcc -g -Wall -Wextra -fanalyzer -c asm.s -o asm.o

main.o: main.c asm.h
		gcc -g -Wall -Wextra -fanalyzer -c main.c -o main.o

clean:
		rm -f *.o usac10

run: usac10
		./usac10
