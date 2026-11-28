
package de.alalie.dienstplanapi.shifttype;

import org.springframework.stereotype.Component;

@Component
public class ShiftTypeMapper {

    public ShiftType toEntity(ShiftTypeRequest request) {
        ShiftType shiftType = new ShiftType();

        shiftType.setName(request.name());
        shiftType.setAbbreviation(request.abbreviation());
        shiftType.setDefaultStart(request.defaultStart());
        shiftType.setDefaultEnd(request.defaultEnd());

        if (request.color() != null) {
            shiftType.setColor(request.color());
        }

        if (request.active() != null) {
            shiftType.setActive(request.active());
        }

        if (request.sortOrder() != null) {
            shiftType.setSortOrder(request.sortOrder());
        }

        return shiftType;
    }

    public ShiftTypeResponse toResponse(ShiftType shiftType) {
        return new ShiftTypeResponse(
                shiftType.getId(),
                shiftType.getName(),
                shiftType.getAbbreviation(),
                shiftType.getDefaultStart(),
                shiftType.getDefaultEnd(),
                shiftType.getColor(),
                shiftType.isActive(),
                shiftType.getSortOrder(),
                shiftType.getCreatedAt(),
                shiftType.getUpdatedAt()
        );
    }
}
