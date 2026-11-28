package de.alalie.dienstplanapi.shifttype;

import de.alalie.dienstplanapi.common.BusinessRuleException;
import de.alalie.dienstplanapi.common.ConflictException;
import de.alalie.dienstplanapi.common.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ShiftTypeService {
    private final ShiftTypeRepository shiftTypeRepository;

    public ShiftTypeService(ShiftTypeRepository shiftTypeRepository) {
        this.shiftTypeRepository = shiftTypeRepository;
    }

    public List<ShiftType> findAll() {
        return shiftTypeRepository.findAll();
    }

    public ShiftType findById(UUID id) {
        return shiftTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Shift type not found: " + id));
    }

    public ShiftType create(ShiftType shiftType) {
        if (shiftType.getDefaultStart().equals(shiftType.getDefaultEnd())) {
            throw new BusinessRuleException("Start time and end time must not be equal");
        }
        if (shiftTypeRepository.existsByAbbreviation(shiftType.getAbbreviation())) {
            throw new ConflictException("Abbreviation already exists: " + shiftType.getAbbreviation());
        }
        return shiftTypeRepository.save(shiftType);
    }


}
