#include <stdio.h>

int main() {
  int n, i, x;
  int seen[1000] = {0};
  scanf("%d", &n);
  for (i = 0; i < n; i++) {
    scanf("%d", &x);
    if (seen[x] == 0) {
      seen[x] = 1;
      printf("%d ", x);
    }
  }
  printf("\n");
  return 0;
}