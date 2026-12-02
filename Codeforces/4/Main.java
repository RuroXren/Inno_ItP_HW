import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

    }

    /**
     *
     * @param line
     * @return
     */
    public String execute(String line) {
        return "";
    }
}

class NotFoundException extends Exception {
    public String getMessage() {
        return "Referenced child, kindergarten, or application not found";
    }
}

class StatusTransitionException extends Exception {
    public String getMessage() {
        return "Command is not allowed in the current application status";
    }
}

class ValidationException extends Exception {
    public String getMessage() {
        return "Command violates a validation rule";
    }
}

class NoFreePlaceException extends Exception {
    public String getMessage() {
        return "All suitable groups are full";
    }
}

class Registry<K, V> {
    private final Map<K, V> items = new HashMap<>();

    public void add(K key, V value) throws ValidationException {
        if (items.containsKey(key)) {
            throw new ValidationException();
        }
        items.put(key, value);
    }

    public V findValue(K key) {
        return items.get(key);
    }

    public V getValue(K key) throws NotFoundException {
        if (items.containsKey(key)) {
            return items.get(key);
        }
        throw new NotFoundException();
    }
}

enum ApplicationStatus {
    IN_QUEUE,
    OFFERED,
    ENROLLED,
    WITHDRAW
}

enum BenefitCategory {
    OUT_OF_TURN,
    FIRST_PRIORITY,
    PREFERENTIAL,
    NONE
}

class Benefit {
    private final BenefitCategory category;
    private final LocalDate validUntil;

    public Benefit(BenefitCategory category, LocalDate validUntil) {
        this.category = category;
        this.validUntil = validUntil;
    }

    public boolean isActive(LocalDate on) {
        return false;
    }
}

