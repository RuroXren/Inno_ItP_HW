#include <stdio.h>
#include <string.h>

/*
Exercise 1 
Write a program that prompts the user for a string, and prints its reverse 
*/

int main() {
    char msg[1000];

    scanf("%s", msg);
    int l = strlen(msg);

    for( int i = l - 1; i>0; i++ )
        printf("%c", msg[i]);
    return 0;
}
