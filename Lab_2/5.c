#include <stdio.h>

int main() {
  char text[200];
  FILE *f;
  printf("Enter a line of text: ");
  fgets(text, 200, stdin);
  f = fopen("output.txt", "w");
  if (f == NULL) {
    printf("Could not open file\n");
    return 1;
  }
  fputs(text, f);
  fclose(f);
  printf("Saved to output.txt\n");
  return 0;
}