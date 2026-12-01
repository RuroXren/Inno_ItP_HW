#include <stdio.h>

union number {
  unsigned long long value;
  unsigned char bytes[8];
};

void encryption(union number *n) {
  unsigned char temp;
  int i;
  for (i = 0; i < 8; i = i + 2) {
    temp = n->bytes[i];
    n->bytes[i] = n->bytes[i + 1];
    n->bytes[i + 1] = temp;
  }
}

int main() {
  union number n;
  scanf("%llu", &n.value);
  printf("Original message: %llu\n", n.value);
  encryption(&n);
  printf("Encrypted message: %llu\n", n.value);
  encryption(&n);
  printf("Decrypted message: %llu\n", n.value);
  return 0;
}