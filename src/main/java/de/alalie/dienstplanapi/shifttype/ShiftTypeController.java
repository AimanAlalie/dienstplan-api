package de.alalie.dienstplanapi.shifttype;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/shift-types")
public class ShiftTypeController {
    private final ShiftTypeService shiftTypeService;
    private final ShiftTypeMapper shiftTypeMapper;

    public ShiftTypeController(ShiftTypeService shiftTypeService, ShiftTypeMapper shiftTypeMapper) {
        this.shiftTypeService = shiftTypeService;
        this.shiftTypeMapper = shiftTypeMapper;
    }

    @GetMapping
    public List<ShiftTypeResponse> findAll() {
        return shiftTypeService.findAll()
                .stream()
                .map(e -> shiftTypeMapper.toResponse(e))
                .toList();
    }

    @GetMapping("/{id}")
    public ShiftTypeResponse findById(@PathVariable UUID id) {
        ShiftType shiftType = shiftTypeService.findById(id);
        return shiftTypeMapper.toResponse(shiftType);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ShiftTypeResponse create(@Valid @RequestBody ShiftTypeRequest request) {
        ShiftType saved = shiftTypeService.create(shiftTypeMapper.toEntity(request));
        return shiftTypeMapper.toResponse(saved);
    }

}
