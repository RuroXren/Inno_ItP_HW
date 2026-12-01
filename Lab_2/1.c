#include <stdio.h>
#include <string.h>

int main() {
  char s[100];
  int i, len;
  printf("Enter a string: ");
  fgets(s, 100, stdin);
  len = strlen(s);
  if (len > 0 && s[len - 1] == '\n') {
    s[len - 1] = '\0';
    len--;
  }
  for (i = len - 1; i >= 0; i--) {
    printf("%c", s[i]);
  }
  printf("\n");
  return 0;
}