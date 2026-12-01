#include <stdio.h>

int length(char *s) {
  int count = 0;
  while (*s != '\0') {
    count++;
    s++;
  }
  return count;
}

int main() {
  char s[100];
  int len;
  fgets(s, 100, stdin);
  len = length(s);
  if (len > 0 && s[len - 1] == '\n') {
    len--;
  }
  printf("%d\n", len);
  return 0;
}