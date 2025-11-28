package ESINF.domain;

import java.util.List;

/**
 * Represents an item with an ID, priority, and a list of operations.
 * Each item has an entry time and tracks the current operation in the list of operations.
 */
public class Article {
    /**
     * The ID of the article.
     */
    public int id;

    /**
     * The priority of the article.
     */
    Priority priority; // Alterado para String conforme especificado

    /**
     * The list of operations associated with the article.
     */
    List<String> operations;

    /**
     * The entry time of the item in milliseconds.
     */
    private long entryTime;

    /**
     * The index of the current operation in the list of operations.
     */
    private int currentOperation;

    /**
     * Constructs an Item with the specified ID, priority, and operations.
     *
     * @param id         the ID of the article
     * @param priority   the priority of the article (now a String)
     * @param operations the list of operations for the article
     * @throws IllegalArgumentException if operations is null
     */
    public Article(int id, Priority priority, List<String> operations) {
        if (operations == null) {
            throw new IllegalArgumentException("Operations cannot be null");
        }
        this.id = id;
        this.priority = priority;
        this.operations = operations;
        this.currentOperation = 0;
    }

    /**
     * Returns the ID of the article.
     *
     * @return the ID of the article
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the ID of the article.
     *
     * @param id the new ID of the article
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Returns the priority of the article.
     *
     * @return the priority of the article
     */
    public Priority getPriority() {
        return priority;
    }

    /**
     * Sets the priority of the article.
     *
     * @param priority the new priority of the article (now a String)
     */
    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    /**
     * Returns the list of operations for the article.
     *
     * @return the list of operations for the article
     */
    public List<String> getOperations() {
        return operations;
    }

    /**
     * Sets the list of operations for the article.
     *
     * @param operations the new list of operations for the article
     * @throws IllegalArgumentException if operations is null
     */
    public void setOperations(List<String> operations) {
        if (operations == null) {
            throw new IllegalArgumentException("Operations cannot be null");
        }
        this.operations = operations;
    }

    /**
     * Returns the entry time of the article.
     *
     * @return the entry time of the article
     */
    public long getEntryTime() {
        return entryTime;
    }

    /**
     * Sets the entry time of the article.
     *
     * @param entryTime the new entry time of the article
     */
    public void setEntryTime(long entryTime) {
        this.entryTime = entryTime;
    }

    /**
     * Returns the next operation to be executed for this article.
     *
     * @return the next operation, or {@code null} if no operations are available
     */
    public String getNextOperation() {
        if (operations == null || operations.isEmpty()) {
            return null;
        }
        return operations.get(0);
    }

    /**
     * Advances to the next operation in the list.
     */
    public void nextOperation() {
        currentOperation++;
    }

    /**
     * Returns the index of the current operation.
     *
     * @return the index of the current operation
     */
    public int getCurrentOperation() {
        return currentOperation;
    }

    /**
     * Sets the index of the current operation.
     *
     * @param currentOperation the new index of the current operation
     */
    public void setCurrentOperation(int currentOperation) {
        this.currentOperation = currentOperation;
    }

    /**
     * Compares this article with another article based on their priority.
     *
     * @param article the article to be compared
     * @return a negative integer, zero, or a positive integer as this article
     *         has a priority less than, equal to, or greater than the specified article
     */
    public int compareTo(Article article) {
        return this.priority.compareTo(article.priority);
    }

    /**
     * Returns a string representation of the article.
     *
     * @return a string representation of the article, including its ID, priority, and operations
     */
    @Override
    public String toString() {
        return "Article{" + "id=" + id + ", priority='" + priority + '\'' + ", operations=" + operations + '}';
    }
}
