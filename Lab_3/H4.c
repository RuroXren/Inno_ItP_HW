#include <stdio.h>

void read(int *a, int rows, int cols) {
  int i, j;
  for (i = 0; i < rows; i++) {
    for (j = 0; j < cols; j++) {
      scanf("%d", a + i * cols + j);
    }
  }
}

void print(int *a, int rows, int cols) {
  int i, j;
  for (i = 0; i < rows; i++) {
    for (j = 0; j < cols; j++) {
      printf("%d ", *(a + i * cols + j));
    }
    printf("\n");
  }
}

int main() {
  int a[10][10];
  int rows, cols;
  scanf("%d %d", &rows, &cols);
  read(&a[0][0], rows, cols);
  print(&a[0][0], rows, cols);
  return 0;
}