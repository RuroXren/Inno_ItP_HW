#include <stdio.h>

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

void rightTriangle(int n) {
  int i, j;
  for (i = 1; i <= n; i++) {
    for (j = 0; j < i; j++) {
      printf("*");
    }
    printf("\n");
  }
}

void doubleTriangle(int n) {
  int i, j;
  for (i = 1; i <= n; i++) {
    for (j = 0; j < i; j++) {
      printf("*");
    }
    printf("\n");
  }
  for (i = n; i >= 1; i--) {
    for (j = 0; j < i; j++) {
      printf("*");
    }
    printf("\n");
  }
}

void square(int n) {
  int i, j;
  for (i = 0; i < n; i++) {
    for (j = 0; j < n; j++) {
      printf("*");
    }
    printf("\n");
  }
}

int main() {
  int n, choice;
  printf("Enter size: ");
  scanf("%d", &n);
  printf("1 - triangle\n");
  printf("2 - right triangle\n");
  printf("3 - double triangle\n");
  printf("4 - square\n");
  scanf("%d", &choice);
  if (choice == 1) {
    triangle(n);
  } else if (choice == 2) {
    rightTriangle(n);
  } else if (choice == 3) {
    doubleTriangle(n);
  } else if (choice == 4) {
    square(n);
  } else {
    printf("Wrong choice\n");
  }
  return 0;
}