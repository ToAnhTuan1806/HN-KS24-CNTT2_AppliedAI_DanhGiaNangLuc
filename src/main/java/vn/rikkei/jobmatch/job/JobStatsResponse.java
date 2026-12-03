package vn.rikkei.jobmatch.job;

import java.util.List;

public record JobStatsResponse(List<LevelStats> byLevel) {

    public record LevelStats(String level, long openJobs, long applications) {
    }
}
