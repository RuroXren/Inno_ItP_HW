#include <stdio.h>
#include <string.h>

int main() {
  char password[10];
  char guess[4];
  int len, attempts = 0, found = 0;
  int a, b, c;

  fgets(password, 10, stdin);
  len = strlen(password);
  if (len > 0 && password[len - 1] == '\n') {
    password[len - 1] = '\0';
  }

  for (a = 32; a <= 126 && found == 0; a++) {
    guess[0] = a;
    guess[1] = '\0';
    attempts++;
    if (strcmp(guess, password) == 0) {
      found = 1;
    }
  }
  for (a = 32; a <= 126 && found == 0; a++) {
    for (b = 32; b <= 126 && found == 0; b++) {
      guess[0] = a;
      guess[1] = b;
      guess[2] = '\0';
      attempts++;
      if (strcmp(guess, password) == 0) {
        found = 1;
      }
    }
  }
  for (a = 32; a <= 126 && found == 0; a++) {
    for (b = 32; b <= 126 && found == 0; b++) {
      for (c = 32; c <= 126 && found == 0; c++) {
        guess[0] = a;
        guess[1] = b;
        guess[2] = c;
        guess[3] = '\0';
        attempts++;
        if (strcmp(guess, password) == 0) {
          found = 1;
        }
      }
    }
  }

  if (found == 1) {
    printf("found= %s\n", guess);
    printf("number of attempts= %d\n", attempts);
  } else {
    printf("not found\n");
  }
  return 0;
}