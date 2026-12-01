#include <stdio.h>
#include <string.h>

enum role { STUDENT, TA, PROFESSOR };
enum degree { SECONDARY, BACHELOR, MASTER, PHD };

struct member {
  char name[50];
  enum role position;
  enum degree degree;
};

char *roles[] = {"Student", "TA", "Professor"};
char *degrees[] = {"Secondary", "Bachelor", "Master", "PhD"};

int find_role(char *s) {
  int i;
  for (i = 0; i < 3; i++) {
    if (strcmp(s, roles[i]) == 0) {
      return i;
    }
  }
  return 0;
}

int find_degree(char *s) {
  int i;
  for (i = 0; i < 4; i++) {
    if (strcmp(s, degrees[i]) == 0) {
      return i;
    }
  }
  return 0;
}

int main() {
  struct member m[100];
  struct member temp;
  char r[20], d[20];
  int n, i, j;
  printf("Number of members: ");
  scanf("%d", &n);
  for (i = 0; i < n; i++) {
    scanf("%s %s %s", m[i].name, r, d);
    m[i].position = find_role(r);
    m[i].degree = find_degree(d);
  }
  for (i = 0; i < n; i++) {
    for (j = 1; j < n - i; j++) {
      if (m[j - 1].position > m[j].position ||
          (m[j - 1].position == m[j].position &&
           m[j - 1].degree > m[j].degree)) {
        temp = m[j - 1];
        m[j - 1] = m[j];
        m[j] = temp;
      }
    }
  }
  for (i = 0; i < n; i++) {
    printf("%s %s %s\n", m[i].name, roles[m[i].position], degrees[m[i].degree]);
  }
  return 0;
}