import java.util.Scanner;

class Time {
    int hours;
    int minutes;
    int seconds;

    Time(int hours, int minutes, int seconds) {
        this.hours = hours;
        this.minutes = minutes;
        this.seconds = seconds;
    }

    int toSeconds() {
        return hours * 3600 + minutes * 60 + seconds;
    }

    Time difference(Time other) {
        int d = toSeconds() - other.toSeconds();
        if (d < 0) {
            d = -d;
        }
        return new Time(d / 3600, (d % 3600) / 60, d % 60);
    }

    public String toString() {
        return hours + ":" + minutes + ":" + seconds;
    }
}

public class Lab7 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("First time (h m s):");
        Time t1 = new Time(s.nextInt(), s.nextInt(), s.nextInt());
        System.out.println("Second time (h m s):");
        Time t2 = new Time(s.nextInt(), s.nextInt(), s.nextInt());
        System.out.println(t1.difference(t2));
    }
}