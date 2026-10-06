//e.nikitin@innopolis.university
#include <stdio.h>
#include <string.h>
// Define modes to make work easier and make the code cleaner
#define IDLE 0
#define ACTIVE 1
#define SAFE 2
// Define macros is much faster than creating functions
#define abs(a) ((a) < 0 ? (-a) : (a))
#define max(a, b) ((a) > (b) ? (a) : (b))
#define min(a, b) ((a) < (b) ? (a) : (b))

// "print_result" it is my function that helps to write only 1 line in each "Command compare" for output
void print_result(FILE *output, int code, int *accepted, int *rejected) {
    fprintf(output, "R %d\n", code);

    if (code > 0) {
        (*accepted)++;
    } else {
        (*rejected)++;
    }
}

// "start_cmd" function requires 2 integers and 1 pointer. Returns integer as a code and changed "mode"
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

// "stop_cmd" function requires 1 pointer. Returns integer as a code and changed "mode"
int stop_cmd(int *mode) {
    if (*mode != ACTIVE) {
        return -5;
    }

    *mode = IDLE;
    return 2;
}

// "move_cmd" function requires 4 integer and 6 pointers. Returns integer as a code and changed integers like "x, y, battery, heat, mode, distance"
int move_cmd(int dx, int dy, int *x, int *y, int *battery, int *heat, int *mode, int *distance, int cargo, int L) {
    if (*mode != ACTIVE) {
        return -10;
    }
    if (dx == 0 && dy == 0) {
        return -11;
    }

    int px = *x + dx; //px -> proposed destination x
    int py = *y + dy; //py -> proposed destination y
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

// "load_cmd" function requires 5 integers and 1 pointer. Returns integer as a code and changed "cargo"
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

// "unload_cmd" function requires 2 integer and 1 pointer. Returns integer as a code and changed "cargo"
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

// "cool_cmd" function requires 1 integer and 2 pointers. Returns integer as a code and changed integers like "mode, heat"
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

// "recharge_cmd" function requires 5 integers and 2 pointers. Returns integer as a code and changed integers like "mode, battery"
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

// "save_cmd" function requires 6 integers, 1 array and 1 pointer. Returns integer as a code and changed "checkpoint_valid"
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

// "restore_cmd" function requires 1 array and 8 pointers. Returns integer as a code and changed integers like "x, y, battery, heat, cargo, mode, restores"
int restore_cmd(int *x, int *y, int *battery, int *heat, int *cargo, int *mode, int checkpoint[5], int checkpoint_valid, int *restores) {
    if (*mode == ACTIVE) {
        return -70;
    }
    if (checkpoint_valid == 0) {
        return -71;
    }

    *x = checkpoint[0];
    *y = checkpoint[1];
    *battery = checkpoint[2];
    *heat = checkpoint[3];
    *cargo = checkpoint[4];

    *mode = IDLE;
    (*restores)++;
    return 9;
}

int main() {
    // Open files
    FILE *input = fopen("input.txt", "r");
    FILE *output = fopen("output.txt", "w");
    // Input variables
    int B0, BMAX, H0, CAP, L;
    int n;
    // Get input
    fscanf(input, "%d %d %d %d %d", &B0, &BMAX, &H0, &CAP, &L);
    fscanf(input, "%d", &n);
    // Define others variables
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
    // Define "buffers" for commands and for output
    char cmd[20];
    int code;

    int i;
    for (i = 0; i < n; ++i) {
        // Take 1 word
        fscanf(input, "%19s", cmd);
        // Compare to aviable commands
        if (strcmp(cmd, "START") == 0) {
            code = start_cmd(&mode, battery, heat);

            print_result(output, code, &accepted, &rejected);
        } else if (strcmp(cmd, "STOP") == 0) {
            code = stop_cmd(&mode);

            print_result(output, code, &accepted, &rejected);
        } else if (strcmp(cmd, "MOVE") == 0) {
            // This command has 2 inputs. That's why we do fscanf
            int dx, dy;
            fscanf(input, "%d %d", &dx, &dy);

            code = move_cmd(dx, dy, &x, &y, &battery, &heat, &mode, &distance, cargo, L);

            print_result(output, code, &accepted, &rejected);
        } else if (strcmp(cmd, "LOAD") == 0) {
            // This command has 1 input. That's why we do fscanf
            int w;
            fscanf(input, "%d", &w);

            code = load_cmd(w, mode, x, y, &cargo, CAP);

            print_result(output, code, &accepted, &rejected);
        } else if (strcmp(cmd, "UNLOAD") == 0) {
            // This command has 1 input. That's why we do fscanf
            int w;
            fscanf(input, "%d", &w);

            code = unload_cmd(w, mode, &cargo);

            print_result(output, code, &accepted, &rejected);
        } else if (strcmp(cmd, "COOL") == 0) {
            code = cool_cmd(&mode, &heat, battery);

            print_result(output, code, &accepted, &rejected);
        } else if (strcmp(cmd, "RECHARGE") == 0) {
            // This command has 1 input. That's why we do fscanf
            int amount;
            fscanf(input, "%d", &amount);

            code = recharge_cmd(amount, &mode, x, y, &battery, BMAX, heat);

            print_result(output, code, &accepted, &rejected);
        } else if (strcmp(cmd, "SAVE") == 0) {
            code = save_cmd(x, y, battery, heat, cargo, mode, checkpoint, &checkpoint_valid);

            print_result(output, code, &accepted, &rejected);
        } else if (strcmp(cmd, "RESTORE") == 0) {
            code = restore_cmd(&x, &y, &battery, &heat, &cargo, &mode, checkpoint, checkpoint_valid, &restores);

            print_result(output, code, &accepted, &rejected);
        } else if (strcmp(cmd, "STATUS") == 0) {
            fprintf(output, "S %d %d %d %d %d %d %d %d %d %d %d\n", x, y, battery, heat, cargo, mode, distance, accepted, rejected, restores, checkpoint_valid);
        }
    }
    // Final print
    fprintf(output, "F %d %d %d %d %d %d %d %d %d %d %d\n", x, y, battery, heat, cargo, mode, distance, accepted, rejected, restores, checkpoint_valid);

    // We must close opened files
    fclose(input);
    fclose(output);

    // Because our function is "int main() {...}" It must return integer no matter which one 
    return 0;
}