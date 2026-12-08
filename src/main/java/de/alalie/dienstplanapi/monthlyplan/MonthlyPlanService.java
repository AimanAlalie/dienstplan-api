package de.alalie.dienstplanapi.monthlyplan;

import de.alalie.dienstplanapi.common.ConflictException;
import de.alalie.dienstplanapi.common.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class MonthlyPlanService {
    private final MonthlyPlanRepository monthlyPlanRepository;

    public MonthlyPlanService(MonthlyPlanRepository monthlyPlanRepository) {
        this.monthlyPlanRepository = monthlyPlanRepository;
    }

    public List<MonthlyPlan> findAll() {
        return monthlyPlanRepository.findAll();
    }

    public MonthlyPlan findById(UUID id) {
        return monthlyPlanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Monthly Plan not found: " + id));
    }

    public MonthlyPlan create(MonthlyPlan monthlyPlan) {
        if (monthlyPlanRepository.existsByYearAndMonth(monthlyPlan.getYear(), monthlyPlan.getMonth())) {
            throw new ConflictException(
                    "Monthly plan already exists for " + monthlyPlan.getMonth() + "/" + monthlyPlan.getYear());
        }
        return monthlyPlanRepository.save(monthlyPlan);
    }

    public MonthlyPlan publish(UUID id) {
        MonthlyPlan plan = findById(id);
        plan.publish();
        return monthlyPlanRepository.save(plan);
    }

    public MonthlyPlan submitForReview(UUID id) {
        MonthlyPlan review = findById(id);
        review.submitForReview();
        return monthlyPlanRepository.save(review);
    }

    public MonthlyPlan backToDraft(UUID id) {
        MonthlyPlan review = findById(id);
        review.backToDraft();
        return monthlyPlanRepository.save(review);
    }

    public MonthlyPlan archive(UUID id) {
        MonthlyPlan review = findById(id);
        review.archive();
        return monthlyPlanRepository.save(review);
    }
}
