package de.alalie.dienstplanapi.shifttype;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ShiftTypeRepository extends JpaRepository<ShiftType, UUID> {
    boolean existsByAbbreviation(String abbreviation);

}
