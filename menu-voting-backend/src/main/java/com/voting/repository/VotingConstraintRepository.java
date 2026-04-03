package com.voting.repository;

import com.voting.entity.VotingConstraint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface VotingConstraintRepository extends JpaRepository<VotingConstraint, Long> {
    @Query("SELECT vc FROM VotingConstraint vc WHERE vc.constraintDate = :date AND vc.mealType = :mealType")
    Optional<VotingConstraint> findByDateAndMealType(@Param("date") LocalDate date, @Param("mealType") com.voting.entity.Dish.MealType mealType);
    
    List<VotingConstraint> findByConstraintDateAndIsActiveTrue(LocalDate constraintDate);
    
    List<VotingConstraint> findByConstraintDate(LocalDate constraintDate);
}
