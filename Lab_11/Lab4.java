package Lab_11;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;
import java.util.Set;

public class Lab4 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Set<String> set = new HashSet<String>();
        int n = s.nextInt();
        for (int i = 0; i < n; i++) {
            set.add(s.next());
        }
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            String word = it.next();
            if (word.length() % 2 != 0) {
                it.remove();
            }
        }
        System.out.println(set);
    }
}