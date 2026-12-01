#include <stdio.h>
#include <stdlib.h>

void triangle(int n) {
  int i, j;
  for (i = 1; i <= n; i++) {
    for (j = 0; j < n - i; j++) {
      printf(" ");
    }
    for (j = 0; j < 2 * i - 1; j++) {
      printf("*");
    }
    printf("\n");
  }
}

int main(int argc, char *argv[]) {
  int n;
  if (argc < 2) {
    printf("Usage: program n\n");
    return 1;
  }
  n = atoi(argv[1]);
  triangle(n);
  return 0;
}