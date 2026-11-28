
package de.alalie.dienstplanapi.shifttype;

import java.time.Instant;
import java.time.LocalTime;
import java.util.UUID;

public record ShiftTypeResponse(
        UUID id,
        String name,
        String abbreviation,
        LocalTime defaultStart,
        LocalTime defaultEnd,
        String color,
        boolean active,
        Short sortOrder,
        Instant createdAt,
        Instant updatedAt
) {
}
