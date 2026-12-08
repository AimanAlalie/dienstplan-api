package de.alalie.dienstplanapi.monthlyplan;

import java.time.Instant;
import java.util.UUID;

public record MonthlyPlanResponse(
        UUID id,
        short year,
        short month,
        PlanStatus status,
        String notes,
        Instant publishedAt,
        Instant createdAt,
        Instant updatedAt
) {
}
