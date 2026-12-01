#include <stdio.h>

void copy(char *from, char *to) {
  while (*from != '\0') {
    *to = *from;
    from++;
    to++;
  }
  *to = '\0';
}

int main() {
  char a[100], b[100];
  fgets(a, 100, stdin);
  copy(a, b);
  printf("%s", b);
  return 0;
}