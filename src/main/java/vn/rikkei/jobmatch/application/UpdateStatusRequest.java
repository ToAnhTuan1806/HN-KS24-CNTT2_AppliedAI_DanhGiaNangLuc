package vn.rikkei.jobmatch.application;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record UpdateStatusRequest(
        @NotBlank(message = "status là bắt buộc")
        @Pattern(regexp = "^(SUBMITTED|REVIEWING|REJECTED|HIRED)$",
                message = "status phải là SUBMITTED, REVIEWING, REJECTED hoặc HIRED")
        String status) {
}
