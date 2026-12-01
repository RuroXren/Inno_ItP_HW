#include <stdio.h>

union packet {
  unsigned int raw;
  struct {
    unsigned char version : 4;
    unsigned char ihl : 4;
    unsigned char dscp : 6;
    unsigned char ecn : 2;
    unsigned short total_length;
  } parsed;
};

int main() {
  union packet p;
  printf("Enter number: ");
  scanf("%u", &p.raw);
  printf("version = %u\n", p.parsed.version);
  printf("ihl = %u\n", p.parsed.ihl);
  printf("dscp = %u\n", p.parsed.dscp);
  printf("ecn = %u\n", p.parsed.ecn);
  printf("total length = %u\n", p.parsed.total_length);
  return 0;
}