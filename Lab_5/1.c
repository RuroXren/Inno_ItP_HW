#include <stdio.h>

enum day {
    Monday = 1,
    Tuesday = 2,
    Wednesday = 3,
    Thursday = 4,
    Friday = 5,
    Saturday = 6,
    Sunday = 7
};

char* weekday(int dv) {
    switch(dv) {
        case Monday:
        return "Monday";
        case Tuesday:
        return "Tuesday";
        case Wednesday:
        return "Wednesday";
        case Thursday:
        return "Thursday";
        case Friday:
        return "Friday";
        case Saturday:
        return "Saturday";
        case Sunday:
        return "Sunday";
        default:
        return "";
    }
}

int main() {
    int numd;
    scanf("%d", &numd);
    
    printf("%s\n", weekday(numd));
    return 0;
}