package de.alalie.dienstplanapi.monthlyplan;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record MonthlyPlanRequest(
        @NotNull @Min(2026) @Max(2100) Short year,
        @NotNull @Min(1) @Max(12) Short month,
        @Size(max = 1000) String notes

) {
}
