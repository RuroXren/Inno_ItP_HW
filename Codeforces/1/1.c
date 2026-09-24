// First we need import a few important libraries
#include <stdio.h>
#include <string.h>
// and also define rover MODE because it make the code more easier to understand
#define IDLE 0
#define ACTIVE 1
#define SAFE 2
//macros
#define abs(a) ((a) < 0 ? (-a) : (a))
#define max(a, b) ((a) > (b) ? (a) : (b))
#define min(a, b) ((a) < (b) ? (a) : (b))

int start_cmd(int *mode, int battery, int heat) {
    if (*mode == ACTIVE) {
        return -1;
    }
    if (*mode == SAFE) {
        return -2;
    }
    if (battery < 5) {
        return -3;
    }
    if (heat >= 80) {
        return -4;
    }
    *mode = ACTIVE;
    return 1;
}

int stop_cmd(int *mode) {
    if (*mode != ACTIVE) {
        return -5;
    }

    *mode = IDLE;
    return 2;
}

int move_cmd(int dx, int dy, int *x, int *y, int *battery, int *heat, int *mode, int *distance, int cargo, int L) {
    if (*mode != ACTIVE) {
        return -10;
    }
    if (dx == 0 && dy == 0) {
        return -11;
    }
    int px = *x + dx; //px -> proposed destination
    int py = *y + dy; //py -> proposed destination
    if (px < -L || px > L || py < -L || py > L) {
        return -12;
    }
    int d = abs(dx) + abs(dy);
    int E = (2 + cargo) * d;
    if (*battery < E) {
        return -13;
    }

    *x = px;
    *y = py;
    *battery -= E;
    *heat += d + cargo;
    *distance += d;

    if (*heat >= 100 || *battery == 0) {
        *mode = SAFE;
    }
    return 3;
}

int load_cmd(int w, int mode, int x, int y, int *cargo, int CAP) {
    if (mode != IDLE) {
        return -20;
    }
    if (x != 0 || y != 0) {
        return -21;
    }
    if (w <= 0) {
        return -22;
    }
    if ((*cargo + w) > CAP) {
        return -23;
    }
    *cargo += w;
    return 4;
}

int unload_cmd(int w, int mode, int *cargo) {
    if (mode == ACTIVE) {
        return -30;
    }
    if (w <= 0) {
        return -31;
    }
    if (w > *cargo) {
        return -32;
    }
    *cargo -= w;
    return 5;
}

int cool_cmd(int *mode, int *heat, int battery) {
    if (*mode == ACTIVE) {
        return -40;
    }
    *heat = max(0, *heat-25);
    if (*mode == SAFE && *heat < 80 && battery > 0) {
        *mode = IDLE;
    }
    return 6;
}

int recharge_cmd(int amount, int *mode, int x, int y, int *battery, int BMAX, int heat) {
    if (*mode == ACTIVE) {
        return -50;
    }
    if (x != 0 || y != 0) {
        return -51;
    }
    if (amount <= 0) {
        return -52;
    }
    *battery = min(BMAX, *battery+amount);
    if (*mode == SAFE && heat < 80 && *battery > 0) {
        *mode = IDLE;
    }
    return 7;
}

int save_cmd(int x, int y, int battery, int heat, int cargo, int mode, int checkpoint[5], int *checkpoint_valid) {
    if (mode != IDLE) {
        return -60;
    }
    checkpoint[0] = x;
    checkpoint[1] = y;
    checkpoint[2] = battery;
    checkpoint[3] = heat;
    checkpoint[4] = cargo;

    *checkpoint_valid = 1;
    return 8;
}

int restore_cmd(int *x, int *y, int *battery, int *heat, int *cargo, int *mode, int checkpoint[5], int *checkpoint_valid, int *restores) {
    if (*mode == ACTIVE) {
        return -70;
    }
    if (*checkpoint_valid == 0) {
        return -71;
    }
    *x = checkpoint[0];
    *y = checkpoint[1];
    *battery = checkpoint[2];
    *heat = checkpoint[3];
    *cargo = checkpoint[4];
    *mode = IDLE;
    *restores += 1;

    return 9;
}

int main() {
    // This part very important because without this part the problem will not be solved
    FILE *input = fopen("input.txt", "r");
    FILE *output = fopen("output.txt", "w");
    // Input variables
    int B0, BMAX, H0, CAP, L;
    int n;
    // Scaning input file
    fscanf(input, "%d %d %d %d %d", &B0, &BMAX, &H0, &CAP, &L);
    fscanf(input, "%d", &n);
    // define variables
    int x = 0;
    int y = 0;

    int battery = B0;
    int heat = H0;

    int cargo = 0;

    int mode = IDLE;
    int distance = 0;
    int accepted = 0;
    int rejected = 0;
    int restores = 0;
    int checkpoint_valid = 0;
    int checkpoint[5];
    // How i understand we need some buffer to store current command and command result
    char cmd[20];
    int code;

    int i;
    for (i = 0; i < n; ++i) {
        fscanf(input, "%19s", cmd);
        if (strcmp(cmd, "START") == 0) {
            code = start_cmd(&mode, battery, heat);
            fprintf(output, "R %d\n", code);

            if (code > 0) {
                accepted++;
            } else {
                rejected++;
            }

        } else if (strcmp(cmd, "STOP") == 0) {
            code = stop_cmd(&mode);
            fprintf(output, "R %d\n", code);

            if (code > 0) {
                accepted++;
            } else {
                rejected++;
            }
        } else if (strcmp(cmd, "MOVE") == 0) {
            //This command has 2 integers so we need 2 LOCAL variables
            int dx, dy;
            fscanf(input, "%d %d", &dx, &dy);

            code = move_cmd(dx, dy, &x, &y, &battery, &heat, &mode, &distance, cargo, L);
            fprintf(output, "R %d\n", code);

            if (code > 0) {
                accepted++;
            } else {
                rejected++;
            }
        } else if (strcmp(cmd, "LOAD") == 0) {
            //Same as MOVE but it has 1 integer
            int w;
            fscanf(input, "%d", &w);

            code = load_cmd(w, mode, x, y, &cargo, CAP);
            fprintf(output, "R %d\n", code);

            if (code > 0) {
                accepted++;
            } else {
                rejected++;
            }
        } else if (strcmp(cmd, "UNLOAD") == 0) {
            int w;
            fscanf(input, "%d", &w);

            code = unload_cmd(w, mode, &cargo);
            fprintf(output, "R %d\n", code);

            if (code > 0) {
                accepted++;
            } else {
                rejected++;
            }
        } else if (strcmp(cmd, "COOL") == 0) {
            code = cool_cmd(&mode, &heat, battery);
            fprintf(output, "R %d\n", code);

            if (code > 0) {
                accepted++;
            } else {
                rejected++;
            }
        } else if (strcmp(cmd, "RECHARGE") == 0) {
            int amount;
            fscanf(input, "%d", &amount);

            code = recharge_cmd(amount, &mode, x, y, &battery, BMAX, heat);
            fprintf(output, "R %d\n", code);

            if (code > 0) {
                accepted++;
            } else {
                rejected++;
            }
        } else if (strcmp(cmd, "SAVE") == 0) {
            code = save_cmd(x, y, battery, heat, cargo, mode, checkpoint, &checkpoint_valid);
            fprintf(output, "R %d\n", code);

            if (code > 0) {
                accepted++;
            } else {
                rejected++;
            }
        } else if (strcmp(cmd, "RESTORE") == 0) {
            code = restore_cmd(&x, &y, &battery, &heat, &cargo, &mode, checkpoint, &checkpoint_valid, &restores);
            fprintf(output, "R %d\n", code);

            if (code > 0) {
                accepted++;
            } else {
                rejected++;
            }
        } else if (strcmp(cmd, "STATUS") == 0) {
            fprintf(output, "S %d %d %d %d %d %d %d %d %d %d %d\n", x, y, battery, heat, cargo, mode, distance, accepted, rejected, restores, checkpoint_valid);
        }
    }
    fprintf(output, "F %d %d %d %d %d %d %d %d %d %d %d", x, y, battery, heat, cargo, mode, distance, accepted, rejected, restores, checkpoint_valid);

    fclose(input);
    fclose(output);
    return 0;
}