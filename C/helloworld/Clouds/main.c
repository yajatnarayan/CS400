#include <stdio.h>
#include <stdlib.h>

typedef struct{
    int density;
    char *distribution;
    char *height;
} Clouds;

void type_of_cloud(Clouds *self){
    printf("The cloud density is: %d\n", self->density);
    printf("The cloud distribution is: %s\n", self->distribution);
    printf("The cloud height is: %s\n", self->height);

}

int main()
{
    Clouds *ptr = malloc(sizeof(Clouds));
    ptr->density = 80;
    ptr->distribution = "sparse";
    ptr->height = "high";

    type_of_cloud(ptr);

    free(ptr);
    ptr = NULL;

    printf("Hello world!\n");
    return 0;
}
