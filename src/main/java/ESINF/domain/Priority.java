package ESINF.domain;

/**
 * Enumeration representing the priority levels for an item.
 * Each priority level has an associated string value.
 */
public enum Priority implements Comparable<Priority> {
    /**
     * High priority level.
     */
    HIGH("HIGH"),

    /**
     * Normal priority level.
     */
    NORMAL("NORMAL"),

    /**
     * Low priority level.
     */
    LOW("LOW");

    /**
     * The string representation of the priority level.
     */
    private String priority;

    /**
     * Constructs a new Priority level with the specified string representation.
     *
     * @param priority the string representation of the priority level
     */
    Priority(String priority) {
        this.priority = priority;
    }

    /**
     * Returns the string representation of the priority level.
     *
     * @return the string representation of the priority level
     */
    public String getPriority() {
        return priority;
    }

    /**
     * Sets the string representation of the priority level.
     *
     * @param priority the new string representation of the priority level
     */
    public void setPriority(String priority) {
        this.priority = priority;
    }
}
