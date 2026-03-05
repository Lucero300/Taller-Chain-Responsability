
package model;

public class SupportRequest {
    private final String description;
    private final Priority priority;

    public SupportRequest(String description, Priority priority) {
        this.description = description;
        this.priority = priority;
    }

    public String getDescription() {
        return description;
    }

    public Priority getPriority() {
        return priority;
    }

    @Override
    public String toString() {
        return "[" + priority + "] " + description;
    }
}
