package vn.rikkei.jobmatch.ai;

import java.util.List;

public record AiMatchResponse(
        List<String> skills,
        String level,
        List<MatchedJob> matches,
        String model) {

    public record MatchedJob(
            Long jobId,
            String title,
            String company,
            int score,
            String reason) {
    }
}
