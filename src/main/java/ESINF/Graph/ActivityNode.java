package ESINF.Graph;

import ESINF.Graph.map.MapVertex;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ActivityNode<V, E> extends MapVertex<V, E> {
    private String descr;
    private E duration;
    private String durationUnit;
    private double totCost;
    private List<String> predecessors;
    private Set<ActivityNode<V, E>> incomingEdges;
    private Set<ActivityNode<V, E>> outgoingEdges;

    public ActivityNode(V id, String descr, E duration, String durationUnit, double totCost, List<String> predecessors) {
        super(id);
        this.descr = descr;
        this.duration = duration;
        this.durationUnit = durationUnit;
        this.totCost = totCost;
        this.incomingEdges = new HashSet<>();
        this.outgoingEdges = new HashSet<>();
        this.predecessors = predecessors;
    }

    public V getId() {
        return getElement();
    }

    public String getDescription() {
        return descr;
    }

    public E getDuration() {
        return duration;
    }

    public String getDurationUnit() {
        return durationUnit;
    }

    public double getCost() {
        return totCost;
    }

    public Set<ActivityNode<V, E>> getIncomingEdges() {
        return incomingEdges;
    }

    public void addIncomingEdge(ActivityNode<V, E> incomingEdge) {
        this.incomingEdges.add(incomingEdge);
    }

    public Set<ActivityNode<V, E>> getOutgoingEdges() {
        return outgoingEdges;
    }

    public void addOutgoingEdge(ActivityNode<V, E> outgoingEdge) {
        this.outgoingEdges.add(outgoingEdge);
    }

    public List<String> getPredecessors() {
        return predecessors;
    }



    @Override
    public String toString() {
        return "ActivityNode{" +
                "id=" + getId() +
                ", description='" + descr + '\'' +
                ", duration=" + duration +
                ", durationUnit='" + durationUnit + '\'' +
                ", cost=" + totCost +
                ", predecessors=" + incomingEdges +
                ", children=" + outgoingEdges +
            '}';
}

    public int countDependentActivities() {
        return outgoingEdges.size();
    }

    public int countAppearancesInPaths(Set<ActivityNode<V, E>> visited) {
        if (visited.contains(this)) {
            return 0;
        }
        visited.add(this);
        int count = 1;
        for (ActivityNode<V, E> neighbor : outgoingEdges) {
            count += neighbor.countAppearancesInPaths(visited);
        }
        visited.remove(this);
        return count;
    }

    // src/main/java/ESINF/Graph/ActivityNode.java
    public void setDuration(E duration) {
        this.duration = duration;
    }
}