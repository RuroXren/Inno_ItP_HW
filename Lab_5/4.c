#include <stdio.h>

struct recipe {
  char name[30];
  int count;
  char ingredients[10][30];
  int amount[10];
};

int main() {
  struct recipe book[3];
  int i, j;
  for (i = 0; i < 3; i++) {
    printf("Recipe name: ");
    scanf("%s", book[i].name);
    printf("Number of ingredients: ");
    scanf("%d", &book[i].count);
    while (book[i].count < 2 || book[i].count > 10) {
      printf("Enter number from 2 to 10: ");
      scanf("%d", &book[i].count);
    }
    for (j = 0; j < book[i].count; j++) {
      printf("Ingredient name: ");
      scanf("%s", book[i].ingredients[j]);
      printf("Amount: ");
      scanf("%d", &book[i].amount[j]);
    }
  }
  for (i = 0; i < 3; i++) {
    printf("%d. %s\n", i + 1, book[i].name);
    for (j = 0; j < book[i].count; j++) {
      printf("%d.%d %s - %d\n", i + 1, j + 1, book[i].ingredients[j],
             book[i].amount[j]);
    }
  }
  return 0;
}