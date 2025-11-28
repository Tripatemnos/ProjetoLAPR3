package ESINF.domain;

import ESINF.Graph.ActivityNode;

import java.util.List;
import java.util.Map;

public class CriticalPath {
    private final List<ActivityNode<String, Integer>> criticalPath;
    private final int totalProjectDuration;
    private final Map<String, Integer> earliestStart;
    private final Map<String, Integer> earliestFinish;
    public CriticalPath(List<ActivityNode<String, Integer>> criticalPath, int totalProjectDuration, Map<String, Integer> earliestStart, Map<String, Integer> earliestFinish) {
        this.criticalPath = criticalPath;
        this.totalProjectDuration = totalProjectDuration;
        this.earliestStart = earliestStart;
        this.earliestFinish = earliestFinish;
    }

    public List<ActivityNode<String, Integer>> getCriticalPath() {
        return criticalPath;
    }

    public int getTotalProjectDuration() {
        return totalProjectDuration;
    }

    public Map<String, Integer> getEarliestStart() {
        return earliestStart;
    }

    public Map<String, Integer> getEarliestFinish() {
        return earliestFinish;
    }
}
