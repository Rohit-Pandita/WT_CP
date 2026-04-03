package com.voting.config;

import com.voting.entity.Dish;
import com.voting.entity.VotingConstraint;
import com.voting.repository.VotingConstraintRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Initializes the database with voting constraints on application startup.
 * Users register via /register endpoint
 * Dishes and menus are created by admins via the application
 * NO HARDCODED DATA
 */
@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private VotingConstraintRepository votingConstraintRepository;

    @Override
    public void run(String... args) throws Exception {
        // Only initialize if voting constraints don't exist
        if (votingConstraintRepository.count() > 0) {
            System.out.println("Database already initialized. Skipping constraints setup.");
            return;
        }

        System.out.println("Initializing database with voting time constraints...");
        initializeVotingConstraints();
        System.out.println("✓ Database initialization completed!");
    }

    private void initializeVotingConstraints() {
        LocalDate today = LocalDate.now();

        // Breakfast constraint
        VotingConstraint breakfast = new VotingConstraint();
        breakfast.setMealType(Dish.MealType.BREAKFAST);
        breakfast.setConstraintDate(today);
        breakfast.setVotingStartTime(LocalTime.of(6, 0));
        breakfast.setVotingEndTime(LocalTime.of(9, 30));
        breakfast.setIsActive(true);
        votingConstraintRepository.save(breakfast);

        // Lunch constraint
        VotingConstraint lunch = new VotingConstraint();
        lunch.setMealType(Dish.MealType.LUNCH);
        lunch.setConstraintDate(today);
        lunch.setVotingStartTime(LocalTime.of(10, 0));
        lunch.setVotingEndTime(LocalTime.of(12, 30));
        lunch.setIsActive(true);
        votingConstraintRepository.save(lunch);

        // Dinner constraint
        VotingConstraint dinner = new VotingConstraint();
        dinner.setMealType(Dish.MealType.DINNER);
        dinner.setConstraintDate(today);
        dinner.setVotingStartTime(LocalTime.of(17, 0));
        dinner.setVotingEndTime(LocalTime.of(19, 0));
        dinner.setIsActive(true);
        votingConstraintRepository.save(dinner);

        System.out.println("  ✓ Breakfast voting: 06:00 - 09:30");
        System.out.println("  ✓ Lunch voting: 10:00 - 12:30");
        System.out.println("  ✓ Dinner voting: 17:00 - 19:00");
    }
}
