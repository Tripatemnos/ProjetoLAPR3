package ESINF.domain;

import java.util.Comparator;

/**
 * Provides comparators for comparing Workstation objects based on their time and processing time.
 */
public class WorkstationComparator {

    /**
     * Returns a comparator that compares Workstation objects by their remaining time.
     *
     * @return a comparator that compares Workstation objects by the number of seconds in their time
     */
    public static Comparator<Workstation> compareByTime() {
        return Comparator.comparingInt(o -> o.getTime().getSeconds());
    }

    /**
     * Returns a comparator that compares Workstation objects by their processing time.
     *
     * @return a comparator that compares Workstation objects by the number of seconds in their processing time
     */
    public static Comparator<Workstation> compareByProcessingTime() {
        return Comparator.comparingInt(o -> o.getProcessingTime().getSeconds());
    }
}
