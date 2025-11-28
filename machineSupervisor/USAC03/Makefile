prog: main.o get_number.o
	$(CC) $(CFLAGS) main.o get_number.o $(LDFLAGS) -o prog

main.o: main.c func.h
	$(CC) $(CFLAGS) -c main.c

get_number.o: get_number.s
	$(AS) --64 -o get_number.o get_number.s

clean:
	rm -f *.o prog

run: prog
	./prog

.PHONY:
	clean run
