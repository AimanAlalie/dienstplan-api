package de.alalie.dienstplanapi.shifttype;

import de.alalie.dienstplanapi.common.BusinessRuleException;
import de.alalie.dienstplanapi.common.ConflictException;
import de.alalie.dienstplanapi.common.ResourceNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalTime;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ShiftTypeServiceTest {

    @Mock
    ShiftTypeRepository repository;

    @InjectMocks
    ShiftTypeService service;

    private ShiftType shiftType(String abbreviation, LocalTime start, LocalTime end) {
        ShiftType shiftType = new ShiftType();
        shiftType.setName("Frühdienst");
        shiftType.setAbbreviation(abbreviation);
        shiftType.setDefaultStart(start);
        shiftType.setDefaultEnd(end);
        return shiftType;
    }

    @Test
    void findById_returnsShiftType_whenExists() {
        UUID id = UUID.randomUUID();
        ShiftType shiftType = shiftType("F", LocalTime.of(6, 0), LocalTime.of(14, 0));
        when(repository.findById(id)).thenReturn(Optional.of(shiftType));

        ShiftType result = service.findById(id);

        assertThat(result.getAbbreviation()).isEqualTo("F");
    }

    @Test
    void findById_throwsException_whenNotFound() {
        UUID id = UUID.randomUUID();
        when(repository.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.findById(id))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void create_savesAndReturnsShiftType() {
        ShiftType shiftType = shiftType("F", LocalTime.of(6, 0), LocalTime.of(14, 0));
        when(repository.existsByAbbreviation("F")).thenReturn(false);
        when(repository.save(shiftType)).thenReturn(shiftType);

        ShiftType result = service.create(shiftType);

        assertThat(result).isSameAs(shiftType);
        verify(repository).save(shiftType);
    }

    @Test
    void create_allowsNightShiftOverMidnight() {
        ShiftType nightShift = shiftType("N", LocalTime.of(22, 0), LocalTime.of(6, 0));
        when(repository.existsByAbbreviation("N")).thenReturn(false);
        when(repository.save(nightShift)).thenReturn(nightShift);

        ShiftType result = service.create(nightShift);

        assertThat(result).isSameAs(nightShift);
    }

    @Test
    void create_throwsBusinessRuleException_whenStartEqualsEnd() {
        ShiftType shiftType = shiftType("F", LocalTime.of(8, 0), LocalTime.of(8, 0));

        assertThatThrownBy(() -> service.create(shiftType))
                .isInstanceOf(BusinessRuleException.class);
        verify(repository, never()).save(any());
    }

    @Test
    void create_throwsConflictException_whenAbbreviationExists() {
        ShiftType shiftType = shiftType("F", LocalTime.of(6, 0), LocalTime.of(14, 0));
        when(repository.existsByAbbreviation("F")).thenReturn(true);

        assertThatThrownBy(() -> service.create(shiftType))
                .isInstanceOf(ConflictException.class);
        verify(repository, never()).save(any());
    }
}
