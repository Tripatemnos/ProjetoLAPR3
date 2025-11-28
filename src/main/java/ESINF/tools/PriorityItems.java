package ESINF.tools;

import ESINF.domain.Article;
import ESINF.domain.Priority;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Spliterator;
import java.util.function.Consumer;

public class PriorityItems implements Iterable<Article> {

    private final LinkedList<Article> items;

    public PriorityItems() {
        this.items = new LinkedList<>();
    }

    public void add(Article item) {
        if (isEmpty()) {
            items.add(item);
        } else {
            addItemInOrder(item);
        }
    }

    public void addFirst(Article item) {
        items.addFirst(item);
    }

    public void addLast(Article item) {
        items.addLast(item);
    }

    public Article poll() {
        return items.poll();
    }

    public Article peek() {
        return items.peek();
    }

    public boolean remove(Article item) {
        return items.remove(item);
    }

    public boolean removeAll(List<Article> itemsToRemove) {
        return items.removeAll(itemsToRemove);
    }

    public boolean contains(Article item) {
        return items.contains(item);
    }

    public int size() {
        return items.size();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    @Override
    public Iterator<Article> iterator() {
        return items.iterator();
    }

    @Override
    public void forEach(Consumer<? super Article> action) {
        items.forEach(action);
    }

    @Override
    public Spliterator<Article> spliterator() {
        return items.spliterator();
    }

    private void addItemInOrder(Article item) {
        if (item.getPriority().equals(Priority.LOW)) {
            items.addLast(item);
        } else {
            int index = findInsertIndex(item);
            items.add(index, item);
        }
    }

    private int findInsertIndex(Article item) {
        int index = items.size() - 1;
        while (index >= 0 && items.get(index).compareTo(item) > 0) {
            index--;
        }
        return index + 1;
    }
}
