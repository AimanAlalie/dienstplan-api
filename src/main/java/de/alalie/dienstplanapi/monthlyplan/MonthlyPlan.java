package de.alalie.dienstplanapi.monthlyplan;

import de.alalie.dienstplanapi.common.ConflictException;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "monthly_plans")
public class MonthlyPlan {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(name = "year", nullable = false)
    private short year;
    @Column(name = "month", nullable = false)
    private short month;
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private PlanStatus status = PlanStatus.DRAFT;
    @Column(name = "notes")
    private String notes;
    private Instant publishedAt;

    @CreationTimestamp
    @Column(name = "created_at")
    private Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private Instant updatedAt;

    public UUID getId() {
        return id;
    }


    public short getYear() {
        return year;
    }

    public void setYear(short year) {
        this.year = year;
    }

    public short getMonth() {
        return month;
    }

    public void setMonth(short month) {
        this.month = month;
    }

    public PlanStatus getStatus() {
        return status;
    }


    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Instant getPublishedAt() {
        return publishedAt;
    }


    public Instant getCreatedAt() {
        return createdAt;
    }


    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void publish() {
        if (status != PlanStatus.REVIEW) {
            throw new ConflictException("Only plans in REVIEW can be published. Current status: " + status);
        }
        status = PlanStatus.PUBLISHED;
        publishedAt = Instant.now();
    }

    public void submitForReview() {
        if (status != PlanStatus.DRAFT) {
            throw new ConflictException("Only plans in DRAFT can be submitted for review. Current status: " + status);
        }
        status = PlanStatus.REVIEW;
    }

    public void backToDraft() {
        if (status != PlanStatus.REVIEW) {
            throw new ConflictException("Only plans in REVIEW can be moved back to DRAFT. Current status: " + status);
        }
        status = PlanStatus.DRAFT;
    }

    public void archive() {
        if (status != PlanStatus.PUBLISHED) {
            throw new ConflictException("Only plans in PUBLISHED can be archived. Current status: " + status);
        }
        status = PlanStatus.ARCHIVED;
    }


}
