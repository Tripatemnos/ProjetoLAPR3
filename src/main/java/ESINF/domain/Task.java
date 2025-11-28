package ESINF.domain;

import java.util.List;

public class Task {
    private String id;
    private String name;
    private int duration;
    private String unit;
    private int cost;
    private List<String> dependencies;

    public Task(String id, String name, int duration, String unit, int cost, List<String> dependencies) {
        this.id = id;
        this.name = name;
        this.duration = duration;
        this.unit = unit;
        this.cost = cost;
        this.dependencies = dependencies;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getDuration() { return duration; }
    public String getUnit() { return unit; }
    public int getCost() { return cost; }
    public List<String> getDependencies() { return dependencies; }

    @Override
    public String toString() {
        return "Task{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", duration=" + duration +
                ", unit='" + unit + '\'' +
                ", cost=" + cost +
                ", dependencies=" + dependencies +
                '}';
    }
}