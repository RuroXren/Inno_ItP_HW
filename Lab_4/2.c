#include <stdio.h>

struct exam_day {
  int day;
  char month[20];
  int year;
};

struct student {
  char name[30];
  char surname[30];
  int group;
  struct exam_day exam;
};

int main() {
  struct student s;
  printf("Name: ");
  scanf("%s", s.name);
  printf("Surname: ");
  scanf("%s", s.surname);
  printf("Group: ");
  scanf("%d", &s.group);
  printf("Exam day: ");
  scanf("%d", &s.exam.day);
  printf("Exam month: ");
  scanf("%s", s.exam.month);
  printf("Exam year: ");
  scanf("%d", &s.exam.year);

  printf("%s %s, group %d, exam: %d %s %d\n", s.name, s.surname, s.group,
         s.exam.day, s.exam.month, s.exam.year);
  return 0;
}