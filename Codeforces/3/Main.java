import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;

/*
The whole code has 4 part:
    1. Performer and Ticket
    2. Stage and Performance
    3. Festival
    4. CommandProcessor

I also added JavaDoc for class, interface, methods that have more than "return a;"
*/

/* FIRST PART */

/**
 * Represents the ticket types, each with its own price.
 */
enum TicketType {
    STANDARD(30),
    VIP(60),
    BACKSTAGE(100);

    private int price;

    /**
     * Creates a ticket type with the specified price.
     *
     * @param price the ticket price
     */
    private TicketType(int price) {
        this.price = price;
    }

    public int getPrice() {
        return price;
    }
}

/**
 * Represents an object that can produce a report.
 */
interface Reportable {
    /**
     * Returns a report describing this object.
     *
     * @return the report
     */
    public String getReport();
}

/**
 * Represents a purchased ticket.
 */
class Ticket implements Reportable {
    private final int id;
    private String purchaserName;
    private TicketType type;

    /**
     * Creates a ticket with the specified id, purchaser and type.
     *
     * @param id        the ticket id
     * @param purchaser the purchaser name
     * @param type      the ticket type
     */
    public Ticket(int id, String purchaser, TicketType type) {
        this.id = id;
        this.purchaserName = purchaser;
        this.type = type;
    }

    @Override
    public String getReport() {
        return "#" + id + " " + purchaserName + " | " + type + " | " + type.getPrice();
    }

    /**
     * Returns a short confirmation message shown after a successful sale.
     *
     * @return the sale confirmation
     */
    public String getSaleConfirmation() {
        return "Ticket #" + id + " sold: " + type + " - " + type.getPrice();
    }
}

/**
 * Base class for all performers.
 */
abstract class Performer implements Reportable {
    private final int id;
    private String name;
    private int duration;
    private int fee;

    /**
     * Creates a performer with the specified parameters.
     *
     * @param id       the performer id
     * @param name     the performer name
     * @param duration the performance duration
     * @param fee      the performance fee
     */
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

    /**
     * Returns the performer type identifier (e.g. {@code SINGER}, {@code BAND},
     * {@code DJ}).
     *
     * @return the performer type identifier
     */
    public abstract String getType();

    /**
     * Performs the act.
     *
     * @return a human-readable description of the performance
     */
    public abstract String perform();

    /**
     * Returns the first (repeating) part of the report.
     *
     * @return the first part of the report
     */
    protected String commonReportPart() {
        return "#" + id + " " + getType() + " " + name + " | ";
    }

    /**
     * Returns the last (repeating) part of the report.
     *
     * @return the last part of the report
     */
    protected String commonReportPart2() {
        return " | duration=" + duration + " | " + "fee=" + fee;
    }
}

/**
 * A performer that performs with a specific voice type.
 */
class Singer extends Performer {
    private String voiceType;

    /**
     * Creates a singer with the specified parameters.
     *
     * @param id        the singer id
     * @param name      the singer name
     * @param voiceType the voice type
     * @param duration  the performance duration
     * @param fee       the performance fee
     */
    public Singer(int id, String name, String voiceType, int duration, int fee) {
        super(id, name, duration, fee);
        this.voiceType = voiceType;
    }

    @Override
    public String getReport() {
        return commonReportPart() + "voice=" + voiceType + commonReportPart2();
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

/**
 * A performer that performs as a band with a specific number of members.
 */
class Band extends Performer {
    private int members;

    /**
     * Creates a band with the specified parameters.
     *
     * @param id       the band id
     * @param name     the band name
     * @param members  the number of members
     * @param duration the performance duration
     * @param fee      the performance fee
     */
    public Band(int id, String name, int members, int duration, int fee) {
        super(id, name, duration, fee);
        this.members = members;
    }

    @Override
    public String getReport() {
        return commonReportPart() + "members=" + members + commonReportPart2();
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

/**
 * A performer that performs music in a specific genre.
 */
class DJ extends Performer {
    private String genre;

    /**
     * Creates a DJ with the specified parameters.
     *
     * @param id       the DJ id
     * @param name     the DJ name
     * @param genre    the music genre
     * @param duration the performance duration
     * @param fee      the performance fee
     */
    public DJ(int id, String name, String genre, int duration, int fee) {
        super(id, name, duration, fee);
        this.genre = genre;
    }

    @Override
    public String getReport() {
        return commonReportPart() + "genre=" + genre + commonReportPart2();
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

/* SECOND PART */

/**
 * Represents a stage on which performances are held.
 */
class Stage {
    private final int id;
    private String name;
    private int maxShows;
    private List<Performance> performances;

    /**
     * Creates a stage with the specified parameters.
     *
     * @param id       the stage id
     * @param name     the stage name
     * @param maxShows the maximum number of shows
     */
    public Stage(int id, String name, int maxShows) {
        this.id = id;
        this.name = name;
        this.maxShows = maxShows;
        this.performances = new ArrayList<>();
    }

    /**
     * Checks whether the stage is full.
     *
     * @return {@code true} if the stage has reached its maximum number of shows
     */
    public boolean isFull() {
        return performances.size() >= maxShows;
    }

    /**
     * Checks whether the given time interval overlaps with any scheduled
     * performance.
     *
     * @param start the interval start hour
     * @param end   the interval end hour
     * @return {@code true} if the interval overlaps a scheduled performance
     */
    public boolean overlaps(int start, int end) {
        for (Performance perf : performances) {
            if (start < perf.getEndHour() && end > perf.getStartHour()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Adds a performance to the stage's schedule.
     *
     * @param p the performance to add
     */
    public void addPerformance(Performance p) {
        performances.add(p);
    }

    /* Own functions */
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}

/**
 * Represents a scheduled performance on a stage.
 */
class Performance implements Reportable {
    private Performer performer;
    private Stage stage;
    private int startHour;

    /**
     * Creates a performance with the specified parameters.
     *
     * @param performer the performer
     * @param stage     the stage
     * @param startHour the performance start hour
     */
    public Performance(Performer performer, Stage stage, int startHour) {
        this.performer = performer;
        this.stage = stage;
        this.startHour = startHour;
    }

    public int getStartHour() {
        return startHour;
    }

    /**
     * Returns the performance end hour.
     *
     * @return the end hour, calculated as the start hour plus the performer
     *         duration
     */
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

/* THIRD PART */

class Festival {
    // CONSTANTS
    private static final int START_BUDGET = 2000;
    private static final int MAX_TICKETS = 200;
    private static final int FIRST_HOUR = 10;
    private static final int LAST_START_HOUR = 22;
    private static final int LAST_HOUR = 23;

    private static final int MAIN_STAGE_ID = 1;
    private static final String MAIN_STAGE_NAME = "Main Stage";
    private static final int MAIN_STAGE_MAX_SHOWS = 4;

    private static final int ALPHA_STAGE_ID = 2;
    private static final String ALPHA_STAGE_NAME = "Alpha Stage";
    private static final int ALPHA_STAGE_MAX_SHOWS = 3;

    private static final int BETA_STAGE_ID = 3;
    private static final String BETA_STAGE_NAME = "Beta Stage";
    private static final int BETA_STAGE_MAX_SHOWS = 2;
    // UML
    private List<Performer> performers;
    private List<Stage> stages;
    private List<Performance> performances;
    private List<Ticket> tickets;
    private EnumMap<TicketType, Integer> ticketCounts;
    private int budget;
    private int ticketRevenue;
    private int performerExpenses;
    // Own variables
    private int nextPerformerId;
    private int nextTicketId;

    public Festival() {
        this.budget = START_BUDGET;
        this.ticketRevenue = 0;
        this.performerExpenses = 0;

        this.performers = new ArrayList<>();
        this.stages = new ArrayList<>();
        this.performances = new ArrayList<>();
        this.tickets = new ArrayList<>();

        this.nextPerformerId = 1;
        this.nextTicketId = 1;

        stages.add(new Stage(MAIN_STAGE_ID, MAIN_STAGE_NAME, MAIN_STAGE_MAX_SHOWS));
        stages.add(new Stage(ALPHA_STAGE_ID, ALPHA_STAGE_NAME, ALPHA_STAGE_MAX_SHOWS));
        stages.add(new Stage(BETA_STAGE_ID, BETA_STAGE_NAME, BETA_STAGE_MAX_SHOWS));

        this.ticketCounts = new EnumMap<>(TicketType.class);
        for (TicketType tick : TicketType.values()) {
            ticketCounts.put(tick, 0);
        }
    }

    public String addSinger(String name, String voiceType, int duration, int fee) {
        return regPerf(new Singer(nextPerformerId, name, voiceType, duration, fee));
    }

    public String addBand(String name, int members, int duration, int fee) {
        return regPerf(new Band(nextPerformerId, name, members, duration, fee));
    }

    public String addDJ(String name, String genre, int duration, int fee) {
        return regPerf(new DJ(nextPerformerId, name, genre, duration, fee));
    }

    public String schedule(int performerId, int stageId, int startHour) {
        Performer perf = findPerf(performerId);
        Stage stage = findStage(stageId);

        if (perf == null || stage == null) {
            return "Error: Impossible scheduling.";
        }
        for (Performance p : performances) {
            if (p.getPerformer().getId() == performerId) {
                return "Error: Performer already scheduled.";
            }
        }
        int endHour = startHour + perf.getDuration();
        if (startHour < FIRST_HOUR || startHour > LAST_START_HOUR || endHour > LAST_HOUR) {
            return "Error: Timing problem.";
        }
        if (stage.isFull()) {
            return "Error: Stage has reached its maximum number of performances.";
        }
        if (stage.overlaps(startHour, startHour + perf.getDuration())) {
            return "Error: Overlapping.";
        }
        int fee = perf.getFee();
        if (fee > budget) {
            return "Error: Insufficient budget.";
        }

        budget = budget - fee;
        performerExpenses = performerExpenses + fee;

        Performance newPerformance = new Performance(perf, stage, startHour);
        performances.add(newPerformance);
        stage.addPerformance(newPerformance);

        return perf.getName() + " scheduled on " + stage.getName() + " at " + startHour + ":00";
    }

    public String sell(String purchaserName, TicketType type) {
        if (tickets.size() >= MAX_TICKETS) {
            return "Error: Maximum ticket capacity reached";
        }

        Ticket newTicket = new Ticket(nextTicketId, purchaserName, type);
        tickets.add(newTicket);
        nextTicketId++;

        ticketCounts.put(type, ticketCounts.get(type) + 1);

        int price = type.getPrice();
        ticketRevenue = ticketRevenue + price;
        budget = budget + price;

        return newTicket.getSaleConfirmation();
    }

    public String performersReport() {
        String msg1 = "PERFORMERS:\n";
        if (performers.isEmpty()) {
            return msg1 + "No performers registered.";
        }
        String msg2 = "";
        for (Performer p : performers) {
            msg2 = msg2 + p.getReport() + "\n";
        }
        msg2 = msg2.replaceAll("\\R+$", "");
        return msg1 + msg2;
    }

    public String programReport(boolean includeMessages) {
        String msg1 = "FESTIVAL PROGRAM:\n";
        if (performances.isEmpty()) {
            return msg1 + "No performances scheduled.";
        }
        List<Performance> sortedPerformances = new ArrayList<>(performances);
        sortedPerformances.sort(Comparator
                .comparingInt(Performance::getStartHour)
                .thenComparingInt(p -> p.getStage().getId())
                .thenComparingInt(p -> p.getPerformer().getId()));

        String msg2 = "";
        for (Performance p : sortedPerformances) {
            if (includeMessages) {
                msg2 = msg2 + p.getReport() + "\n" + p.getPerformer().perform() + "\n";
            } else {
                msg2 = msg2 + p.getReport() + "\n";
            }
        }
        msg2 = msg2.replaceAll("\\R+$", "");
        return msg1 + msg2;
    }

    public String ticketsReport() {
        String msg1 = "TICKETS:\n";
        if (tickets.isEmpty()) {
            return msg1 + "No tickets sold.";
        }
        String msg2 = "";
        for (Ticket t : tickets) {
            msg2 = msg2 + t.getReport() + "\n";
        }
        msg2 = msg2.replaceAll("\\R+$", "");
        return msg1 + msg2;
    }

    public String budgetReport() {
        return "Budget: " + budget + "\nRevenue: " + ticketRevenue + "\nExpenses: " + performerExpenses + "\nProfit: "
                + getProfit();
    }

    public String finalReport() {
        String title = "FESTIVAL STATISTICS:\n";
        String performe = "Registered performers: " + performers.size() + "\n";
        String performa = "Scheduled performances: " + performances.size() + "\n";
        String ticket = "Tickets sold: " + tickets.size() + "\n";
        String tickType = "";
        for (TicketType t : TicketType.values()) {
            tickType = tickType + t + " tickets: " + ticketCounts.get(t) + "\n";
        }
        return programReport(true) + "\n" + title + performe + performa + ticket + tickType + budgetReport();
    }

    public int getProfit() {
        return ticketRevenue - performerExpenses;
    }

    // Own methods
    private String regPerf(Performer performer) {
        performers.add(performer);
        nextPerformerId++;
        return "Performer #" + performer.getId() + " registered: " + performer.getName();
    }

    private Performer findPerf(int id) {
        for (Performer perf : performers) {
            if (perf.getId() == id) {
                return perf;
            }
        }
        return null;
    }

    private Stage findStage(int id) {
        for (Stage st : stages) {
            if (st.getId() == id) {
                return st;
            }
        }
        return null;
    }

}

public class Main {
    public static void main(String[] args) {

    }
}
