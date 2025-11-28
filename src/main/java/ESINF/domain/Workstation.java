package ESINF.domain;

/**
 * Represents a workstation in a simulation, characterized by its ID, operation,
 * processing time, and the current item being processed.
 */
public class Workstation {
    /**
     * The ID of the workstation.
     */
    private String id;

    /**
     * The operation performed by the workstation.
     */
    private String operation;

    /**
     * The processing time associated with the workstation.
     */
    private Time processingTime;

    /**
     * The remaining time for the current operation.
     */
    private Time time;

    /**
     * The current item being processed at the workstation.
     */
    private Article currentItem;

    /**
     * Constructs a Workstation with the specified ID, operation, and time.
     *
     * @param id        the ID of the workstation
     * @param operation the operation performed by the workstation
     * @param time      the time allocated for the operation
     * @throws IllegalArgumentException if ID or operation is null or empty
     */
    public Workstation(String id, String operation, Time time) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("ID cannot be null or empty");
        }
        if (operation == null || operation.isEmpty()) {
            throw new IllegalArgumentException("Operation cannot be null or empty");
        }
        this.id = id;
        this.operation = operation;
        this.processingTime = new Time(0);
        this.time = time;
        this.currentItem = null;
    }

    /**
     * Returns the ID of the workstation.
     *
     * @return the ID of the workstation
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the ID of the workstation.
     *
     * @param id the new ID of the workstation
     * @throws IllegalArgumentException if ID is null or empty
     */
    public void setId(String id) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("ID cannot be null or empty");
        }
        this.id = id;
    }

    /**
     * Returns the operation performed by the workstation.
     *
     * @return the operation performed by the workstation
     */
    public String getOperation() {
        return operation;
    }

    /**
     * Sets the operation performed by the workstation.
     *
     * @param operation the new operation performed by the workstation
     * @throws IllegalArgumentException if operation is null or empty
     */
    public void setOperation(String operation) {
        if (operation == null || operation.isEmpty()) {
            throw new IllegalArgumentException("Operation cannot be null or empty");
        }
        this.operation = operation;
    }

    /**
     * Returns the processing time for the workstation.
     *
     * @return a new Time object representing the processing time
     */
    public Time getProcessingTime() {
        return new Time(processingTime.getSeconds());
    }

    /**
     * Sets the processing time for the workstation.
     *
     * @param processingTime the new processing time for the workstation
     */
    public void setProcessingTime(Time processingTime) {
        this.processingTime = processingTime;
    }

    /**
     * Returns the remaining time for the current operation.
     *
     * @return a new Time object representing the remaining time
     */
    public Time getTime() {
        return new Time(time.getSeconds());
    }

    /**
     * Increments the processing time by the specified number of seconds.
     *
     * @param seconds the number of seconds to add to the processing time
     */
    public void incrementTimer(int seconds) {
        this.processingTime.increment(seconds);
    }

    /**
     * Sets the remaining time for the current operation.
     *
     * @param time the new time for the operation
     */
    public void setTime(Time time) {
        this.time = time;
    }

    /**
     * Returns the current item being processed at the workstation.
     *
     * @return the current item being processed
     */
    public Article getCurrentItem() {
        return currentItem;
    }

    /**
     * Sets the current item being processed at the workstation.
     *
     * @param currentItem the new current item being processed
     */
    public void setCurrentItem(Article currentItem) {
        this.currentItem = currentItem;
    }

    /**
     * Decrements the processing time by the specified number of seconds.
     * If the decrement would result in a negative time, the processing time is set to zero.
     *
     * @param seconds the number of seconds to subtract from the processing time
     */
    public void decrementTimer(int seconds) {
        if (this.processingTime.getSeconds() > seconds) {
            this.processingTime.decrement(seconds);
        } else {
            this.processingTime.setSeconds(0);
        }
    }

    /**
     * Returns a string representation of the workstation, including its ID, operation, and time.
     *
     * @return a string representation of the workstation
     */
    @Override
    public String toString() {
        return "Workstation{" + "id=" + id + ", operation=" + operation + ", time=" + time + '}';
    }
}
