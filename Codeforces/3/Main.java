/* e.nikitin@innopolis.university */

import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CommandProcessor processor = new CommandProcessor();
        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNextLine()) {
            if (!processor.process(scanner.nextLine())) {
                break;
            }
        }
    }
}

/*
 * The whole code has 4 part:
 * 1. Performer and Ticket
 * 2. Stage and Performance
 * 3. Festival
 * 4. CommandProcessor
 * 
 * I also added JavaDoc for class, interface, methods that have more than simple
 * return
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

/**
 * Manages the festival: performers, stages, schedule, ticket sales and budget.
 */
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

    /**
     * Creates a festival with the default stages, starting budget and empty
     * collections.
     */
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

    /**
     * Registers a singer.
     *
     * @param name      the singer name
     * @param voiceType the voice type
     * @param duration  the performance duration
     * @param fee       the performance fee
     * @return a registration confirmation message
     */
    public String addSinger(String name, String voiceType, int duration, int fee) {
        return regPerf(new Singer(nextPerformerId, name, voiceType, duration, fee));
    }

    /**
     * Registers a band.
     *
     * @param name     the band name
     * @param members  the number of members
     * @param duration the performance duration
     * @param fee      the performance fee
     * @return a registration confirmation message
     */
    public String addBand(String name, int members, int duration, int fee) {
        return regPerf(new Band(nextPerformerId, name, members, duration, fee));
    }

    /**
     * Registers a DJ.
     *
     * @param name     the DJ name
     * @param genre    the music genre
     * @param duration the performance duration
     * @param fee      the performance fee
     * @return a registration confirmation message
     */
    public String addDJ(String name, String genre, int duration, int fee) {
        return regPerf(new DJ(nextPerformerId, name, genre, duration, fee));
    }

    /**
     * Schedules a performer on a stage at the given hour if all conditions are met.
     *
     * <p>
     * Checks that the performer and stage exist, the performer is not already
     * scheduled, the timing is valid, the stage is not full, no overlap occurs and
     * the budget is sufficient. On success, deducts the fee from the budget.
     * </p>
     *
     * @param performerId the performer id
     * @param stageId     the stage id
     * @param startHour   the performance start hour
     * @return a success message or an error description
     */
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

    /**
     * Sells a ticket to the specified purchaser.
     *
     * <p>
     * Fails if the maximum ticket capacity has been reached. On success,
     * updates the ticket count by type, the revenue and the budget.
     * </p>
     *
     * @param purchaserName the purchaser name
     * @param type          the ticket type
     * @return a sale confirmation or an error description
     */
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

    /**
     * Builds a report of all registered performers.
     *
     * @return the performers report
     */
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

    /**
     * Builds a report of the festival program, sorted by start hour, stage and
     * performer.
     *
     * @param includeMessages whether to include the performer's performance
     *                        description
     * @return the program report
     */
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

    /**
     * Builds a report of all sold tickets.
     *
     * @return the tickets report
     */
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

    /**
     * Builds a budget report with budget, revenue, expenses and profit.
     *
     * @return the budget report
     */
    public String budgetReport() {
        return "Budget: " + budget + "\nRevenue: " + ticketRevenue + "\nExpenses: " + performerExpenses + "\nProfit: "
                + getProfit();
    }

    /**
     * Builds the final festival statistics report: program, counts and budget.
     *
     * @return the final report
     */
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

    /**
     * Registers a performer and assigns it the next id.
     *
     * @param performer the performer to register
     * @return a registration confirmation message
     */
    private String regPerf(Performer performer) {
        performers.add(performer);
        nextPerformerId++;
        return "Performer #" + performer.getId() + " registered: " + performer.getName();
    }

    /**
     * Finds a performer by id.
     *
     * @param id the performer id
     * @return the performer, or {@code null} if not found
     */
    private Performer findPerf(int id) {
        for (Performer perf : performers) {
            if (perf.getId() == id) {
                return perf;
            }
        }
        return null;
    }

    /**
     * Finds a stage by id.
     *
     * @param id the stage id
     * @return the stage, or {@code null} if not found
     */
    private Stage findStage(int id) {
        for (Stage st : stages) {
            if (st.getId() == id) {
                return st;
            }
        }
        return null;
    }

}

/* FOURTH PART */

/**
 * Processes text commands entered by the user and delegates them to the
 * {@link Festival}.
 */
class CommandProcessor {
    /* Positions of the command arguments in the tokens array. */
    private static final int INDEX_3 = 3;
    private static final int INDEX_4 = 4;
    private static final int INDEX_5 = 5;

    private Festival festival;

    /**
     * Creates a command processor with a new {@link Festival}.
     */
    public CommandProcessor() {
        this.festival = new Festival();
    }

    /**
     * Processes one input line and executes the corresponding command.
     *
     * <p>
     * Supported commands: {@code ADD}, {@code PERFORMERS}, {@code SCHEDULE},
     * {@code PROGRAM}, {@code SELL}, {@code TICKETS}, {@code BUDGET}, {@code END}.
     * Blank lines are ignored.
     * </p>
     *
     * @param line the input line
     * @return {@code true} to continue processing, {@code false} after {@code END}
     */
    public boolean process(String line) {
        line = line.trim();
        if (line.isEmpty()) {
            return true;
        }
        String[] tokens = line.split("\\s+");
        String cmd = tokens[0].toUpperCase();

        switch (cmd) {
            case "ADD":
                System.out.println(processAdd(tokens));
                break;
            case "PERFORMERS":
                System.out.println(festival.performersReport());
                break;
            case "SCHEDULE":
                System.out.println(festival.schedule(Integer.parseInt(tokens[1]), Integer.parseInt(tokens[2]),
                        Integer.parseInt(tokens[INDEX_3])));
                break;
            case "PROGRAM":
                System.out.println(festival.programReport(false));
                break;
            case "SELL":
                System.out.println(festival.sell(tokens[1], TicketType.valueOf(tokens[2].toUpperCase())));
                break;
            case "TICKETS":
                System.out.println(festival.ticketsReport());
                break;
            case "BUDGET":
                System.out.println(festival.budgetReport());
                break;
            case "END":
                System.out.println(festival.finalReport());
                return false;
            default:
                return printInvalid();
        }
        return true;
    }

    /**
     * Handles the {@code ADD} command and registers the requested performer type.
     *
     * @param tokens the tokenized input line
     * @return a registration confirmation, or an empty string for an unknown type
     */
    private String processAdd(String[] tokens) {
        String type = tokens[1].toUpperCase();
        switch (type) {
            case "SINGER":
                return festival.addSinger(
                        tokens[2],
                        tokens[INDEX_3],
                        Integer.parseInt(tokens[INDEX_4]),
                        Integer.parseInt(tokens[INDEX_5]));
            case "BAND":
                return festival.addBand(
                        tokens[2],
                        Integer.parseInt(tokens[INDEX_3]),
                        Integer.parseInt(tokens[INDEX_4]),
                        Integer.parseInt(tokens[INDEX_5]));
            case "DJ":
                return festival.addDJ(
                        tokens[2],
                        tokens[INDEX_3],
                        Integer.parseInt(tokens[INDEX_4]),
                        Integer.parseInt(tokens[INDEX_5]));
            default:
                return "";
        }
    }

    /**
     * Catch an unknown command and do nothing.
     *
     * @return {@code true} to continue processing
     */
    private boolean printInvalid() {
        System.out.println("Error: Invalid input argument");
        return true;
    }
}
