
package de.alalie.dienstplanapi.shifttype;

import jakarta.validation.constraints.*;

import java.time.LocalTime;

public record ShiftTypeRequest(

        @NotBlank @Size(max = 100) String name,

        @NotBlank @Size(max = 5) String abbreviation,

        @NotNull LocalTime defaultStart,

        @NotNull LocalTime defaultEnd,

        @Pattern(regexp = "^#[0-9a-fA-F]{6}$") String color,

        Boolean active,

        @Min(0)
        @Max(32767)
        Short sortOrder

) {
}
