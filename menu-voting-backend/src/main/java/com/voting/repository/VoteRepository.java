package com.voting.repository;

import com.voting.entity.Vote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface VoteRepository extends JpaRepository<Vote, Long> {
    @Query("SELECT v FROM Vote v WHERE v.user.id = :userId AND v.dish.id = :dishId AND v.voteDate = :voteDate")
    Optional<Vote> findByUserAndDishAndDate(@Param("userId") Long userId, @Param("dishId") Long dishId, @Param("voteDate") LocalDate voteDate);
    
    @Query("SELECT v FROM Vote v WHERE v.user.id = :userId AND v.dish.mealType = :mealType AND v.voteDate = :voteDate")
    Optional<Vote> findByUserAndMealTypeAndDate(@Param("userId") Long userId, @Param("mealType") com.voting.entity.Dish.MealType mealType, @Param("voteDate") LocalDate voteDate);
    
    List<Vote> findByVoteDate(LocalDate voteDate);
    
    @Query("SELECT v FROM Vote v WHERE v.dish.id = :dishId ORDER BY v.createdAt DESC")
    List<Vote> findVotesByDish(@Param("dishId") Long dishId);
}
