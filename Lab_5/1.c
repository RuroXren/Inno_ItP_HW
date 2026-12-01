#include <stdio.h>

struct date {
  unsigned short day : 5;
  unsigned short month : 4;
  unsigned short year : 7;
};

int main() {
  struct date birthday;
  birthday.day = 15;
  birthday.month = 6;
  birthday.year = 2006 - 1900;
  printf("%u.%u.%u\n", birthday.day, birthday.month, birthday.year + 1900);
  printf("%d\n", (int)sizeof(birthday));
  return 0;
}