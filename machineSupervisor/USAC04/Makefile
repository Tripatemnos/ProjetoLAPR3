prog: main.o format_command.o get_number_binary.o
    gcc -no-pie main.o format_command.o get_number_binary.o -o prog

main.o: main.c format_command.h
    gcc -g -Wall -Wextra -fanalyzer -c main.c
    
format_command.o: format_command.s
    as --64 -o format_command.o format_command.s

get_number_binary.o: get_number_binary.s
    as --64 -o get_number_binary.o get_number_binary.s
        
test: format_command.o test_format_command.o get_number_binary.o
    gcc -g -no-pie format_command.o test_format_command.o get_number_binary.o -o test_prog
    ./test_prog

test_format_command.o: test_format_command.c format_command.h
    gcc -g -Wall -Wextra -fanalyzer -c test_format_command.c
    
clean:
    rm -f *.o prog test_prog
    
run: prog
    ./prog  
