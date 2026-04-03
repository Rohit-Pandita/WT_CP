package com.voting.repository;

import com.voting.entity.Dish;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface DishRepository extends JpaRepository<Dish, Long> {
    List<Dish> findByMenuDateAndMealType(LocalDate menuDate, Dish.MealType mealType);
    
    List<Dish> findByMenuDate(LocalDate menuDate);
    
    List<Dish> findByMealType(Dish.MealType mealType);
    
    @Query("SELECT d FROM Dish d WHERE d.menuDate = :menuDate ORDER BY d.voteCount DESC")
    List<Dish> findTopDishesOfDay(@Param("menuDate") LocalDate menuDate);
}
