#include <stdio.h>
#include <string.h>

int main() {
  char s[200];
  int count[26] = {0};
  char letters[26];
  int freq[26];
  int n = 0, i, j, len, max = 0, level, ti;
  char tc;

  fgets(s, 200, stdin);
  len = strlen(s);
  for (i = 0; i < len; i++) {
    if (s[i] >= 'a' && s[i] <= 'z') {
      count[s[i] - 'a']++;
    }
  }
  for (i = 0; i < 26; i++) {
    if (count[i] > 0) {
      letters[n] = 'a' + i;
      freq[n] = count[i];
      n++;
    }
  }
  for (i = 0; i < n; i++) {
    for (j = 1; j < n; j++) {
      if (freq[j - 1] < freq[j]) {
        ti = freq[j - 1];
        freq[j - 1] = freq[j];
        freq[j] = ti;
        tc = letters[j - 1];
        letters[j - 1] = letters[j];
        letters[j] = tc;
      }
    }
  }
  for (i = 0; i < n; i++) {
    if (freq[i] > max) {
      max = freq[i];
    }
  }
  for (i = 0; i < n; i++) {
    printf("%c ", letters[i]);
  }
  printf("\n");
  for (level = max; level >= 1; level--) {
    for (i = 0; i < n; i++) {
      if (freq[i] >= level) {
        printf(". ");
      } else {
        printf("  ");
      }
    }
    printf("\n");
  }
  return 0;
}