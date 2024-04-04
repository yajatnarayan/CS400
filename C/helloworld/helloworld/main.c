#include <stdio.h>
#include <stdlib.h>

void modifyInt(int *p) {
    *p = 10; // Modifies the original int
}
int main()
{
    int a = 2;
    int *p = &a;

    printf("a = %d   &a = %p   p = %p *p = %d", a, &a, p, *p);

    int **arr = malloc(5 * sizeof(int*));
    for(int i = 0; i < 5; i++){
            *(arr + i) = malloc(5 * sizeof(int));
    }

    for(int i = 0; i < 5; i++){
        for(int j = 0; j < 5; j++){
            *(*(arr + i) + j) = j + 1;
        }
    }

    for(int i = 0; i < 5; i++){
        for(int j = 0; j < 5; j++){
            printf("%d", *(*(arr + i) + j));
        }
        printf("\n");
    }

    // Free the allocated memory
    for(int i = 0; i < 5; i++) {
        free(arr[i]);
    }
    free(arr);
    arr = NULL;

    int b = 5;
    modifyInt(&b); // Pass pointer to a
    // a is now 10
    printf("%d", b);
    printf(sizeof(int));


    return 0;
}
