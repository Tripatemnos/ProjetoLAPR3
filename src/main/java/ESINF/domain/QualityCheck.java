package ESINF.domain;

import java.util.Objects;

public class QualityCheck implements Comparable<QualityCheck> {
    private String description;
    private int priority;

    public QualityCheck(String description, int priority) {
        this.description = description;
        this.priority = priority;
    }

    public String getDescription() {
        return description;
    }

    public int getPriority() {
        return priority;
    }

    @Override
    public int compareTo(QualityCheck other) {
        return Integer.compare(this.priority, other.priority);
    }

    @Override
    public String toString() {
        return "QualityCheck{" +
                "description='" + description + '\'' +
                ", priority=" + priority +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        QualityCheck that = (QualityCheck) o;
        return priority == that.priority && Objects.equals(description, that.description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, priority);
    }
}