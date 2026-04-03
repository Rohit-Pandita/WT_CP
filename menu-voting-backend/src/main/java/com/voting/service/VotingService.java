package com.voting.service;

import com.voting.entity.Vote;
import com.voting.entity.Dish;
import com.voting.entity.User;
import com.voting.repository.VoteRepository;
import com.voting.repository.DishRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class VotingService {

    @Autowired
    private VoteRepository voteRepository;

    @Autowired
    private DishRepository dishRepository;

    /**
     * User votes for a dish for a specific meal
     * Returns 1 if vote is successful, 0 if already voted, -1 if error
     */
    public int castVote(User user, Long dishId, LocalDate voteDate) {
        Optional<Dish> dishOptional = dishRepository.findById(dishId);
        
        if (dishOptional.isEmpty()) {
            return -1; // Dish not found
        }

        Dish dish = dishOptional.get();

        // Check if user already voted for this meal on the same date
        Optional<Vote> existingVote = voteRepository.findByUserAndMealTypeAndDate(
                user.getId(),
                dish.getMealType(),
                voteDate
        );

        if (existingVote.isPresent()) {
            return 0; // Already voted for this meal
        }

        // Create and save new vote
        Vote vote = new Vote();
        vote.setUser(user);
        vote.setDish(dish);
        vote.setVoteDate(voteDate);
        vote.setCreatedAt(LocalDateTime.now());

        voteRepository.save(vote);

        // Increment vote count on dish
        dish.setVoteCount(dish.getVoteCount() + 1);
        dishRepository.save(dish);

        return 1; // Vote successful
    }

    /**
     * Get the top voted dish for a specific meal on a given date
     */
    public Optional<Dish> getTopDishForMeal(LocalDate date, Dish.MealType mealType) {
        return dishRepository.findByMenuDateAndMealType(date, mealType).stream()
                .max((d1, d2) -> Integer.compare(d1.getVoteCount(), d2.getVoteCount()));
    }

    /**
     * Check if user has voted for a specific meal on a given date
     */
    public boolean hasUserVotedForMeal(User user, Dish.MealType mealType, LocalDate voteDate) {
        return voteRepository.findByUserAndMealTypeAndDate(user.getId(), mealType, voteDate).isPresent();
    }

    /**
     * Get user's vote for a specific dish
     */
    public Optional<Vote> getUserVote(User user, Long dishId, LocalDate voteDate) {
        return voteRepository.findByUserAndDishAndDate(user.getId(), dishId, voteDate);
    }

    /**
     * Remove a vote (optional - for reversing a vote)
     */
    public boolean removeVote(Long voteId) {
        Optional<Vote> voteOptional = voteRepository.findById(voteId);
        
        if (voteOptional.isEmpty()) {
            return false;
        }

        Vote vote = voteOptional.get();
        Dish dish = vote.getDish();
        
        // Decrement vote count
        if (dish.getVoteCount() > 0) {
            dish.setVoteCount(dish.getVoteCount() - 1);
            dishRepository.save(dish);
        }

        voteRepository.deleteById(voteId);
        return true;
    }
}
