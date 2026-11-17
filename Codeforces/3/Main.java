import java.util.ArrayList;
import java.util.List;

//For now we will write classes from less dependent to more dependent

enum TicketType {
    STANDARD(30),
    VIP(60),
    BACKSTAGE(100);

    private int price;

    private TicketType(int price) {
        this.price = price;
    }

    public int getPrice() {
        return price;
    }
}

interface Reportable {
    public String getReport();
}

class Ticket implements Reportable {
    private final int id;
    private String purchaserName;
    private TicketType type;

    public Ticket(int id, String purchaser, TicketType type) {
        this.id = id;
        this.purchaserName = purchaser;
        this.type = type;
    }

    @Override
    public String getReport() {
        return "#" + id + " " + purchaserName + " | " + type + " | " + type.getPrice();
    }

    public String getSaleConfirmation() {
        return "Ticket #" + id + " sold: " + type + " - " + type.getPrice();
    }
}

abstract class Performer implements Reportable {
    private final int id;
    private String name;
    private int duration;
    private int fee;

    public Performer(int id, String name, int duration, int fee) {
        this.id = id;
        this.name = name;
        this.duration = duration;
        this.fee = fee;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getDuration() {
        return duration;
    }

    public int getFee() {
        return fee;
    }

    public abstract String getType();

    public abstract String perform();

    protected String commonReportPart() {
        return "#" + id + " " + getType() + " " + name + " | ";
    } /* protected - visible for self and child */
}

class Singer extends Performer {
    private String voiceType;

    public Singer(int id, String name, String voiceType, int duration, int fee) {
        super(id, name, duration, fee);
        this.voiceType = voiceType;
    }

    @Override
    public String getReport() {
        return commonReportPart() + "voice=" + voiceType + " | duration=" + getDuration() + " | " + "fee=" + getFee();
    }

    @Override
    public String getType() {
        return "SINGER";
    }

    @Override
    public String perform() {
        return getType() + ": " + getName() + " is performing with " + voiceType + " voice.";
    }
}

class Band extends Performer {
    private int members;

    public Band(int id, String name, int members, int duration, int fee) {
        super(id, name, duration, fee);
        this.members = members;
    }

    @Override
    public String getReport() {
        return commonReportPart() + "members=" + members + " | duration=" + duration + " | " + "fee=" + fee;
    }

    @Override
    public String getType() {
        return "BAND";
    }

    @Override
    public String perform() {
        return getType() + ": " + getName() + " are performing with " + members + " member(s).";
    }
}

class DJ extends Performer {
    private String genre;

    public DJ(int id, String name, String genre, int duration, int fee) {
        super(id, name, duration, fee);
        this.genre = genre;
    }

    @Override
    public String getReport() {
        return commonReportPart() + "genre=" + genre + " | duration=" + duration + " | " + "fee=" + fee;
    }

    @Override
    public String getType() {
        return "DJ";
    }

    @Override
    public String perform() {
        return getType() + ": " + getName() + " is performing " + genre + " music.";
    }
}

class Stage {
    private final int id;
    private String name;
    private int maxShows;
    private List<Performance> performances;

    public Stage(int id, String name, int maxShows) {
        this.id = id;
        this.name = name;
        this.maxShows = maxShows;
        this.performances = new ArrayList<>();
    }

    public boolean isFull() {
        return performances.size() >= maxShows;
    }

    public boolean overlaps(int start, int end) {
    }

    public void addPerformance(Performance p) {
    }

    /* We need more functions than specified in UML diagram */
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}

class Performance implements Reportable {
    private Performer performer;
    private Stage stage;
    private int startHour;

    public Performance(Performer performer, Stage stage, int startHour) {
        this.performer = performer;
        this.stage = stage;
        this.startHour = startHour;
    }

    public int getStartHour() {
        return startHour;
    }

    public int getEndHour() {
        return startHour + performer.getDuration();
    }

    /* We need more functions than specified in UML diagram */
    public Performer getPerformer() {
        return performer;
    }

    public Stage getStage() {
        return stage;
    }

    @Override
    public String getReport() {
        return startHour + ":00-" + getEndHour() + ":00 | " + stage.getName() + " | " + performer.getName() + " ("
                + performer.getType() + ")";
    }
}

public class Main {
    public static void main(String[] args) {

    }
}
