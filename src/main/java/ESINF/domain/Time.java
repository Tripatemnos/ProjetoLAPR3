package ESINF.domain;

/**
 * Represents a time duration in seconds. Allows initialization from minutes and seconds,
 * and provides methods to increment, decrement, and retrieve the time value.
 */
public class Time {
    /**
     * The time in seconds.
     */
    int seconds;

    /**
     * Constructs a Time object with the specified minutes and seconds.
     *
     * @param minutes the number of minutes
     * @param seconds the number of seconds
     */
    public Time(int minutes, int seconds) {
        this.seconds = minutes * 60 + seconds;
    }

    /**
     * Constructs a Time object with the specified seconds.
     *
     * @param seconds the time duration in seconds
     */
    public Time(int seconds) {
        this.seconds = seconds;
    }

    /**
     * Returns the time in seconds.
     *
     * @return the time in seconds
     */
    public int getSeconds() {
        return seconds;
    }

    /**
     * Sets the time duration in seconds.
     *
     * @param seconds the time duration in seconds
     */
    public void setSeconds(int seconds) {
        this.seconds = seconds;
    }

    /**
     * Increments the time by a specified number of seconds.
     *
     * @param seconds the number of seconds to add to the current time
     */
    public void increment(int seconds) {
        this.seconds += seconds;
    }

    /**
     * Decrements the time by a specified number of seconds. If the decrement
     * would result in a negative time, the time is set to zero.
     *
     * @param seconds the number of seconds to subtract from the current time
     */
    public void decrement(int seconds) {
        if (this.seconds > seconds) {
            this.seconds -= seconds;
        } else {
            this.seconds = 0;
        }
    }

    /**
     * Returns a string representation of the time in seconds.
     *
     * @return a string representing the time in seconds
     */
    @Override
    public String toString() {
        return seconds + " seconds";
    }

    /**
     * Compares this Time object with another for equality based on the seconds value.
     *
     * @param o the object to compare with
     * @return {@code true} if the other object is a Time with the same seconds value, {@code false} otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Time time = (Time) o;
        return seconds == time.seconds;
    }
}
