#include <stdio.h>
#include "asm.h"

#define ARRAY_SIZE 5

int buffer[] = {10, 20, 30, 40, 50};    // Buffer circular com capacidade para 5 elementos
int length = 5;        					// Tamanho do buffer
int head = 3;       					// Índice do próximo elemento a ser inserido
int tail = 1;         					// Índice do próximo elemento a ser removido
int num_elements = 0;					// Número de elementos no buffer (atualizado ao chamar get_n_element)
int nn = 1;								// Numero elementos a remover do buffer / passar para array
int array[ARRAY_SIZE];					// Array
int result = 0;							// Resultado US08


int main() {
    num_elements = get_n_element(buffer, length, &tail, &head);
    printf("Resultado: %d elementos\n", num_elements);
    
    // ---------------------------------------------------------------
    
    printf("Buffer inicial: ");
    for (int i = 0; i < length; i++) {
        printf("%d ", buffer[i]);
    }
    printf("\n");
    
    result = move_n_to_array(buffer, length, &head, &tail, nn, array);
    if (result == 0)
	{
		printf("Não há elementos suficientes!\n");
	}else
	{
		printf("Elementos movidos com sucesso:\n Array: ");
        for (int i = 0; i < nn; i++) {
            printf("%d ", array[i]);
        }
        printf("\n");
	}
    
    return 0;
}
