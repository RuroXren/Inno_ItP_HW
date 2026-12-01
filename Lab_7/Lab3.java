package Lab_7;

class Time {
    private int hours;
    private int minutes;
    private int seconds;

    Time(int hours) {
        this(hours, 0, 0);
    }

    Time(int hours, int minutes) {
        this(hours, minutes, 0);
    }

    Time(int hours, int minutes, int seconds) {
        this.hours = hours;
        this.minutes = minutes;
        this.seconds = seconds;
        normalize();
    }

    private void normalize() {
        minutes = minutes + seconds / 60;
        seconds = seconds % 60;
        hours = hours + minutes / 60;
        minutes = minutes % 60;
        hours = hours % 24;
    }

    Time inc() {
        seconds++;
        normalize();
        return this;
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

class TimeCreator {
    Time create(int hours) {
        return new Time(hours);
    }

    Time create(int hours, int minutes) {
        return new Time(hours, minutes);
    }

    Time create(int hours, int minutes, int seconds) {
        return new Time(hours, minutes, seconds);
    }
}

public class Lab3 {
    public static void main(String[] args) {
        TimeCreator creator = new TimeCreator();
        Time t1 = creator.create(10, 30, 15);
        Time t2 = creator.create(12, 45);
        System.out.println(t1);
        System.out.println(t2);
        System.out.println(t1.difference(t2));
        t1.inc().inc().inc();
        System.out.println(t1);
    }
}