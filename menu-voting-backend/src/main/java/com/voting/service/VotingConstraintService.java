package com.voting.service;

import com.voting.entity.VotingConstraint;
import com.voting.entity.Dish;
import com.voting.repository.VotingConstraintRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class VotingConstraintService {

    @Autowired
    private VotingConstraintRepository votingConstraintRepository;

    public VotingConstraint createConstraint(VotingConstraint constraint) {
        if (constraint.getCreatedAt() == null) {
            constraint.setCreatedAt(LocalDateTime.now());
        }
        if (constraint.getUpdatedAt() == null) {
            constraint.setUpdatedAt(LocalDateTime.now());
        }
        if (constraint.getIsActive() == null) {
            constraint.setIsActive(true);
        }
        return votingConstraintRepository.save(constraint);
    }

    public Optional<VotingConstraint> getConstraint(Long id) {
        return votingConstraintRepository.findById(id);
    }

    public VotingConstraint updateConstraint(Long id, VotingConstraint constraintDetails) {
        Optional<VotingConstraint> constraintOptional = votingConstraintRepository.findById(id);
        if (constraintOptional.isPresent()) {
            VotingConstraint constraint = constraintOptional.get();
            if (constraintDetails.getVotingStartTime() != null) {
                constraint.setVotingStartTime(constraintDetails.getVotingStartTime());
            }
            if (constraintDetails.getVotingEndTime() != null) {
                constraint.setVotingEndTime(constraintDetails.getVotingEndTime());
            }
            if (constraintDetails.getIsActive() != null) {
                constraint.setIsActive(constraintDetails.getIsActive());
            }
            constraint.setUpdatedAt(LocalDateTime.now());
            return votingConstraintRepository.save(constraint);
        }
        return null;
    }

    public void deleteConstraint(Long id) {
        votingConstraintRepository.deleteById(id);
    }

    public Optional<VotingConstraint> getConstraintForMealAndDate(LocalDate date, Dish.MealType mealType) {
        return votingConstraintRepository.findByDateAndMealType(date, mealType);
    }

    public List<VotingConstraint> getConstraintsForDate(LocalDate date) {
        return votingConstraintRepository.findByConstraintDate(date);
    }

    /**
     * Check if voting is currently open for a specific meal
     */
    public boolean isVotingOpen(LocalDate date, Dish.MealType mealType) {
        Optional<VotingConstraint> constraintOptional = getConstraintForMealAndDate(date, mealType);
        
        if (constraintOptional.isEmpty() || !constraintOptional.get().getIsActive()) {
            return false;
        }

        LocalTime currentTime = LocalTime.now();
        VotingConstraint constraint = constraintOptional.get();

        return !currentTime.isBefore(constraint.getVotingStartTime()) &&
               !currentTime.isAfter(constraint.getVotingEndTime());
    }

    /**
     * Get time remaining for voting in seconds
     */
    public long getTimeRemainingForVoting(LocalDate date, Dish.MealType mealType) {
        Optional<VotingConstraint> constraintOptional = getConstraintForMealAndDate(date, mealType);
        
        if (constraintOptional.isEmpty()) {
            return 0;
        }

        LocalTime endTime = constraintOptional.get().getVotingEndTime();
        LocalTime currentTime = LocalTime.now();

        if (currentTime.isAfter(endTime)) {
            return 0;
        }

        return Math.abs(endTime.toSecondOfDay() - currentTime.toSecondOfDay());
    }
}
