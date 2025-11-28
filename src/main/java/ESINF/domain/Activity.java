package ESINF.domain;

import java.util.List;

public class Activity {
    private String activKey;
    private String descr;
    private int duration;
    private String durationUnit;
    private double totCost;
    private List<String> predecessors;

    public Activity(String activKey, String descr, int duration, String durationUnit, double totCost, List<String> predecessors) {
        this.activKey = activKey;
        this.descr = descr;
        this.duration = duration;
        this.durationUnit = durationUnit;
        this.totCost = totCost;
        this.predecessors = predecessors;
    }

    public String getActivKey() {
        return activKey;
    }

    public void setActivKey(String activKey) {
        this.activKey = activKey;
    }

    public String getDescr() {
        return descr;
    }

    public void setDescr(String descr) {
        this.descr = descr;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getDurationUnit() {
        return durationUnit;
    }

    public void setDurationUnit(String durationUnit) {
        this.durationUnit = durationUnit;
    }

    public double getTotCost() {
        return totCost;
    }

    public void setTotCost(double totCost) {
        this.totCost = totCost;
    }

    public List<String> getPredecessors() {
        return predecessors;
    }

    public void setPredecessors(List<String> predecessors) {
        this.predecessors = predecessors;
    }
}