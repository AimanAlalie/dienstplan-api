
package de.alalie.dienstplanapi.shifttype;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.time.LocalTime;
import java.util.UUID;

@Entity
@Table(
        name = "shift_types",
        indexes = {
                @Index(name = "idx_shift_types_is_active", columnList = "is_active")
        }
)
public class ShiftType {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "name", nullable = false, columnDefinition = "TEXT")
    private String name;

    @Column(name = "abbreviation", nullable = false, unique = true,
            columnDefinition = "TEXT")
    private String abbreviation;

    @Column(name = "default_start", nullable = false)
    private LocalTime defaultStart;

    @Column(name = "default_end", nullable = false)
    private LocalTime defaultEnd;

    @Column(name = "color", nullable = false, columnDefinition = "TEXT")
    private String color = "#3b82f6";

    @Column(name = "is_active", nullable = false)
    private boolean active = true;

    @Column(name = "sort_order", nullable = false)
    private Short sortOrder = 0;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    public UUID getId() {
        return id;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAbbreviation() {
        return abbreviation;
    }

    public void setAbbreviation(String abbreviation) {
        this.abbreviation = abbreviation;
    }

    public LocalTime getDefaultStart() {
        return defaultStart;
    }

    public void setDefaultStart(LocalTime defaultStart) {
        this.defaultStart = defaultStart;
    }

    public LocalTime getDefaultEnd() {
        return defaultEnd;
    }

    public void setDefaultEnd(LocalTime defaultEnd) {
        this.defaultEnd = defaultEnd;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public Short getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(Short sortOrder) {
        this.sortOrder = sortOrder;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }


    public Instant getUpdatedAt() {
        return updatedAt;
    }


}
