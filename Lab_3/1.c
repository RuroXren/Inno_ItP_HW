#include <stdio.h>

int factorial(int n) {
  int result = 1;
  int i;
  for (i = 2; i <= n; i++) {
    result = result * i;
  }
  return result;
}

int main() {
  int start, end, i, num, sum, digit;
  scanf("%d %d", &start, &end);
  printf("The strong numbers are: ");
  for (i = start; i <= end; i++) {
    num = i;
    sum = 0;
    while (num > 0) {
      digit = num % 10;
      sum = sum + factorial(digit);
      num = num / 10;
    }
    if (i != 0 && sum == i) {
      printf("%d ", i);
    }
  }
  printf("\n");
  return 0;
}