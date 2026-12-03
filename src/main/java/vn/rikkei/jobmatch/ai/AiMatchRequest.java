package vn.rikkei.jobmatch.ai;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AiMatchRequest(
        @NotBlank(message = "cv là bắt buộc và không chỉ có khoảng trắng")
        @Size(min = 50, max = 6000, message = "cv phải từ 50 đến 6000 ký tự")
        String cv,
        @Min(value = 1, message = "limit phải từ 1 đến 5")
        @Max(value = 5, message = "limit phải từ 1 đến 5")
        Integer limit) {
}
