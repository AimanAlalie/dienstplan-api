package de.alalie.dienstplanapi.monthlyplan;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MonthlyPlanRepository extends JpaRepository<MonthlyPlan, UUID> {
    boolean existsByYearAndMonth(short year, short month);
}
