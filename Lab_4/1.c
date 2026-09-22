#include <stdio.h>

struct exam_day {
    int day;
    int year;
    char mounth[10];
};

struct student {
    char name[50];
    char surname[50];
    int group_number;
    struct exam_day e
};

int main() {
    struct student s;
    printf("Your name, surname, group number? Also exam day, year, mounth in letter representation: \n");
    scanf(" %50s", s.name);
    scanf(" %50s", s.surname);
    scanf(" %d", &s.group_number);
    scanf(" %d", &s.e.day);
    scanf(" %d", &s.e.year);
    scanf(" %10s", s.e.mounth);
    printf("\nYou printed: \n");
    printf("name - %s\n", s.name);
    printf("surname - %s\n", s.surname);
    printf("group number - %d\n", s.group_number);
    printf("exam day - %d\n", s.e.day);
    printf("exam year - %d\n", s.e.year);
    printf("exam mounth - %s\n", s.e.mounth);
};