/* e.nikitin@innopolis.university */
#include <stdio.h>
#include <string.h>
#include <stdlib.h>

/* Required */
typedef enum {
    ACTIVE,
    RETIRED,
    DISQUALIFIED
} DriverStatus;

typedef enum {
    NORMAL_RACE,
    SPRINT_RACE
} RaceType;

typedef enum {
    FINISHED,
    DID_NOT_FINISH,
    DISQUALIFIED_RESULT
} ResultType;

typedef union {
    float finish_time;
    char *dnf_reason;
    char *disqualification_reason;
} ResultExtra;

typedef struct {
    int driver_id;
    int position;
    ResultType result_type;
    ResultExtra extra;
} RaceResult;

typedef struct {
    int driver_id;
    char *name;
    char *team;

    DriverStatus status;

    int races_completed;
    int wins;
    int points;

    int t_i;
} Driver;

/* My own */
typedef struct {
    int race;
    RaceType r_type;
    int res_count;
    RaceResult *results;
    int finished;
    int dnf;
    int diqa;
    int winner;
} RaceStats;

typedef struct {
    char *name;
    int drivers;
    int points;
    int wins;
} TeamStats;

/* For Dynamic Things */
Driver *drivers;
int d_count;
int d_capacity;

TeamStats *teams;
int t_count;
int t_capacity;

RaceStats *races;
int r_count;

// My Own function that makes life better for me
char *copy(char *string) {
    char *cpy = malloc(strlen(string) + 1);
    if (cpy != NULL) {
        strcpy(cpy, string);
    }
    return cpy;
} // This function need beacause local variables don't save their data

int teams_add(char *t_name) {
    // First we need to check, team existence
    for (int i = 0; i < t_count; i++) {
        if (strcmp(teams[i].name, t_name) == 0) {
            return i;
        }
    }
    // If team not found. We create it
    teams[t_count].name = copy(t_name);
    teams[t_count].drivers = 0;
    teams[t_count].points = 0;
    teams[t_count].wins = 0;

    int n_count = t_count;
    t_count++;
    return n_count;
}

int get_point(RaceType r_type, int pos) {
    if (r_type == NORMAL_RACE) {
        if (pos == 1) return 25;
        if (pos == 2) return 18;
        if (pos == 3) return 15;
        if (pos == 4) return 12;
        if (pos == 5) return 10;
        if (pos == 6) return 8;
        if (pos == 7) return 6;
        if (pos == 8) return 4;
        if (pos == 9) return 2;
        if (pos == 10) return 1;
    } else {
        if (pos == 1) return 8;
        if (pos == 2) return 7;
        if (pos == 3) return 6;
        if (pos == 4) return 5;
        if (pos== 5) return 4;
        if (pos == 6) return 3;
        if (pos == 7) return 2;
        if (pos == 8) return 1;
    }
    return 0;
}

int findd(int d_id) {
    for(int i = 0; i < d_count; i++) {
        if (drivers[i].driver_id == d_id) {
            return i;
        }
    }
    return -1;
}

int d2sort(const void *a, const void *b) {
    const Driver *d1 = (const Driver *)a;
    const Driver *d2 = (const Driver *)b;

    if (d1->points != d2->points) {
        if (d1->points > d2->points) {
            return -1;
        }
        return 1;
    }

    if (d1->wins != d2->wins) {
        if (d1->wins > d2->wins) {
            return -1;
        }
        return 1;
    }

    if (d1->driver_id != d2->driver_id) {
        if (d1->driver_id < d2->driver_id) {
            return -1;
        }
        return 1;
    }
    return 0;
}

/* MAIN */
int main() {
    FILE *in = fopen("input.txt", "r");
    FILE *out = fopen("output.txt", "w");

    int n; /*Drivers*/
    fscanf(in, "%d", &n);

    d_capacity = n + 1;
    d_count = 0;
    drivers = malloc(d_capacity * sizeof(Driver));

    t_capacity = n + 1;
    t_count = 0;
    teams = malloc(t_capacity * sizeof(TeamStats));

    for(int i = 0; i < n; i++) {
        int id;
        char name[31];
        char team[31];

        fscanf(in, "%d %30s %30s", &id, name, team);

        drivers[d_count].driver_id = id;
        drivers[d_count].name = copy(name);
        drivers[d_count].team = copy(team);
        drivers[d_count].status = ACTIVE;
        drivers[d_count].races_completed = 0;
        drivers[d_count].wins = 0;
        drivers[d_count].points = 0;

        int t_i = teams_add(team);
        drivers[d_count].t_i = t_i;
        teams[t_i].drivers++;

        d_count++;
    }
    //We start read the race info and in here we also read the drivers info
    int r; /*Race info*/
    fscanf(in, "%d", &r);
    r_count = r;
    races = malloc(r_count * sizeof(RaceStats));

    for (int i = 0; i < r; i++) {
        int id;
        char r_type[21];

        int k; /*Driver info in current race*/

        fscanf(in, "%d %20s %d", &id, r_type, &k);

        races[i].race = id;
        //Check the RACE
        if (strcmp(r_type, "NORMAL_RACE") == 0) {
            races[i].r_type = NORMAL_RACE;
        } else {
            races[i].r_type = SPRINT_RACE;
        }

        races[i].res_count = k;
        races[i].results = malloc(k * sizeof(RaceResult));
        races[i].finished = 0;
        races[i].dnf = 0;
        races[i].diqa = 0;
        races[i].winner = 0;

        /* Then we start another loop for drivers in current race*/
        for (int j = 0; j < k; j++) {
            int d_id;
            int d_pos;
            char r_text[21];

            fscanf(in, "%d %d %20s", &d_id, &d_pos, r_text);

            if (strcmp(r_text, "FINISHED") == 0) {
                float f_time;
                fscanf(in, "%f", &f_time);

                races[i].results[j].driver_id = d_id;
                races[i].results[j].position = d_pos;
                races[i].results[j].result_type = FINISHED;
                races[i].results[j].extra.finish_time = f_time;
                races[i].finished++;
                //Then we need to give points to drivers and his team

                int idd = findd(d_id);
                // Also we need to give cool revard for our winner in this race
                if (idd != -1) {
                    int point = get_point(races[i].r_type, d_pos);

                    drivers[idd].races_completed++;
                    drivers[idd].points += point;

                    teams[drivers[idd].t_i].points += point;

                    if (d_pos == 1) {
                        drivers[idd].wins++;
                        teams[drivers[idd].t_i].wins++;
                        races[i].winner = d_id;
                    }
                }
            } else if (strcmp(r_text, "DID_NOT_FINISH") == 0) {
                char reason[14];
                fscanf(in, "%13s", reason);

                races[i].results[j].driver_id = d_id;
                races[i].results[j].position = d_pos;
                races[i].results[j].result_type = DID_NOT_FINISH;
                races[i].results[j].extra.dnf_reason = copy(reason);
                races[i].dnf++;
            } else if (strcmp(r_text, "DISQUALIFIED_RESULT") == 0) {
                char reason[25];
                fscanf(in, "%24s", reason);

                races[i].results[j].driver_id = d_id;
                races[i].results[j].position = d_pos;
                races[i].results[j].result_type = DISQUALIFIED_RESULT;
                races[i].results[j].extra.disqualification_reason = copy(reason);
                races[i].diqa++;
            }
        }
    }
    //Finally we start to command part
    int q; /* Commands */
    fscanf(in, "%d", &q);

    for(int i = 0; i < q; i++) {
        char cmd[31];
        fscanf(in, "%30s", cmd);

        if (strcmp(cmd, "STANDINGS") == 0) {
            Driver *sds = malloc(d_count * sizeof(Driver));

            for(int j = 0;j < d_count; j++) {
                sds[j] = drivers[j];
            }

            qsort(sds, d_count, sizeof(Driver), d2sort);

            for(int j = 0;j < d_count; j++) {
                fprintf(out, "%d %s %s %d %d\n", sds[j].driver_id, sds[j].name, sds[j].team, sds[j].points, sds[j].wins);
            }

            free(sds);
        } else if (strcmp(cmd, "DRIVER") == 0) {
            int id;
            fscanf(in, "%d", &id);

            int idd = findd(id);

            if (idd == -1) {
                fprintf(out, "NOT FOUND\n");
            } else {
                fprintf(out, "%d %s %s\n", drivers[idd].driver_id, drivers[idd].name, drivers[idd].team);

                if(drivers[idd].status == ACTIVE) {
                    fprintf(out, "STATUS ACTIVE\n");
                } else if(drivers[idd].status == RETIRED) {
                    fprintf(out, "STATUS RETIRED\n");
                } else {
                    fprintf(out, "STATUS DISQUALIFIED\n");
                }

                fprintf(out, "RACES %d\n", drivers[idd].races_completed);
                fprintf(out, "WINS %d\n", drivers[idd].wins);
                fprintf(out, "POINTS %d\n", drivers[idd].points);
            }
        } else if (strcmp(cmd, "TEAM") == 0) {
            char t_name[32];
            fscanf(in, "%31s", t_name);

            int found = -1;
            for(int j = 0;j < t_count;j++) {
                if (strcmp(teams[j].name, t_name) == 0) {
                    found = j;
                    break;
                }
            }
            fprintf(out, "%s\n", t_name);

            if (found == -1) {
                fprintf(out, "DRIVERS 0\n");
                fprintf(out, "POINTS 0\n");
                fprintf(out, "WINS 0\n");
            } else {
                fprintf(out, "DRIVERS %d\n", teams[found].drivers);
                fprintf(out, "POINTS %d\n", teams[found].points);
                fprintf(out, "WINS %d\n", teams[found].wins);
            }
        } else if (strcmp(cmd, "TOP") == 0) {
            if (d_count == 0) {
                fprintf(out, "NO DATA\n");
            } else {
                int best = 0;

                for(int j = 1;j < d_count;j++) {
                    if (drivers[j].points > drivers[best].points) {
                        best = j;
                    } else if (drivers[j].points == drivers[best].points) {
                        if (drivers[j].wins > drivers[best].wins) {
                            best = j;
                        } else if (drivers[j].wins == drivers[best].wins) {
                            if (drivers[j].driver_id < drivers[best].driver_id) {
                                best = j;
                            }
                        }
                    }
                }

                fprintf(out, "%d %s %s %d\n", drivers[best].driver_id, drivers[best].name, drivers[best].team, drivers[best].points);
            }
        } else if (strcmp(cmd, "ADD_DRIVER") == 0) {
            int id;
            char name[32];
            char team[32];

            fscanf(in, "%d %31s %31s", &id, name, team);
            // Firts we need resize our array
            if (d_count == d_capacity) {
                d_capacity *= 2;

                Driver *n_drivers = realloc(drivers, d_capacity * sizeof(Driver));

                drivers = n_drivers;
            }
            int f_team = -1;
            // Second we need to find team
            for (int j = 0;j < t_count;j++) {
                if (strcmp(teams[j].name, team) == 0) {
                    f_team = j;
                    break;
                }
            }
            
            if (f_team == -1) {
                //But for sure we need also resize this array
                if (t_count == t_capacity) {
                    t_capacity *= 2;

                    TeamStats *n_teams = realloc(teams, t_capacity * sizeof(TeamStats));

                    teams = n_teams;
                }

                f_team = t_count;

                teams[t_count].name = copy(team);
                teams[t_count].drivers = 0;
                teams[t_count].points = 0;
                teams[t_count].wins = 0;

                t_count++;
            }
            // Third we add new driver

            drivers[d_count].driver_id = id;
            drivers[d_count].name = copy(name);
            drivers[d_count].team = copy(team);
            drivers[d_count].status = ACTIVE;
            drivers[d_count].races_completed = 0;
            drivers[d_count].wins = 0;
            drivers[d_count].points = 0;
            drivers[d_count].t_i = f_team;

            teams[f_team].drivers++;
            d_count++;
        } else if (strcmp(cmd, "RETIRE") == 0) {
            int id;
            fscanf(in, "%d", &id);

            int idd = findd(id);
            if (idd != -1) {
                drivers[idd].status = RETIRED;
            }
        } else if (strcmp(cmd, "DISQUALIFY") == 0) {
            int id;
            fscanf(in, "%d", &id);

            int idd = findd(id);
            if (idd != -1) {
                drivers[idd].status = DISQUALIFIED;
            }
        } else if (strcmp(cmd, "RACE_STATS") == 0) {
            int r_id;
            fscanf(in, "%d", &r_id);

            int f_r = -1;

            for(int j = 0;j < r_count;j++) {
                if (races[j].race == r_id) {
                    f_r = j;
                    break;
                }
            }
            if (f_r == -1) {
                fprintf(out, "NOT FOUND\n");
            } else {
                fprintf(out, "RACE %d\n", races[f_r].race);
                fprintf(out, "FINISHED %d\n", races[f_r].finished);
                fprintf(out, "DNF %d\n", races[f_r].dnf);
                fprintf(out, "DISQUALIFIED %d\n", races[f_r].diqa);
                fprintf(out, "WINNER %d\n", races[f_r].winner);
            }
        }
    }
    
    /* FREE ALL */
    // First we need free races
    for (int i = 0;i < r_count;i++) {
        for (int j = 0;j < races[i].res_count;j++) {
            if (races[i].results[j].result_type == DID_NOT_FINISH) {
                free(races[i].results[j].extra.dnf_reason);
            } else if (races[i].results[j].result_type == DISQUALIFIED_RESULT) {
                free(races[i].results[j].extra.disqualification_reason);
            }
        }
        free(races[i].results);
    }
    free(races);

    //Second Drivers
    for (int i = 0;i < d_count;i++) {
        free(drivers[i].name);
        free(drivers[i].team);
    }
    free(drivers);

    // Third Teams
    for (int i = 0;i < t_count;i++) {
        free(teams[i].name);
    }
    free(teams);
    //Actually order to free is not important but for me better do hard part and after make more easy part
    /* ENDING */
    fclose(in);
    fclose(out);
    return 0;
}
/* Only God shall know what I have penned here, for my memory is too frail to retain this creation.
I shall not remember, I shall not know; yet time alone will reveal when I finally comprehend my own work.
O Lord, grant strength unto me and unto my creation—strength capable of enduring all adversities and all ailments.
For in this darkened world, only the light of thawing hope illuminates my path.
Grant me, then, the meaning behind writing such a lengthy text.
This creation of mine is unworthy of me, a sinner. So let it embark upon its journey and rejoice in this existence.
While I, sinful and incorrigible, burn in Hell beyond the veil of death, remember me as I am, and let me proceed toward redemption with my hope intact.
May blessing overtake this code. Though I suffer immeasurable torments for my sins, let them recall that I undertook this task without a single drop of regret.
Let it be but a drop of courage before the Just Judgment. For I shall pray not for myself, but for my creation. */