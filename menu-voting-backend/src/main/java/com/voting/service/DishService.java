package com.voting.service;

import com.voting.dto.DishDTO;
import com.voting.entity.Dish;
import com.voting.entity.Vote;
import com.voting.repository.DishRepository;
import com.voting.repository.VoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DishService {

    @Autowired
    private DishRepository dishRepository;

    @Autowired
    private VoteRepository voteRepository;

    public Dish createDish(Dish dish) {
        if (dish.getCreatedAt() == null) {
            dish.setCreatedAt(LocalDateTime.now());
        }
        if (dish.getUpdatedAt() == null) {
            dish.setUpdatedAt(LocalDateTime.now());
        }
        if (dish.getVoteCount() == null) {
            dish.setVoteCount(0);
        }
        return dishRepository.save(dish);
    }

    public Optional<Dish> getDishById(Long id) {
        return dishRepository.findById(id);
    }

    public Dish updateDish(Long id, Dish dishDetails) {
        Optional<Dish> dishOptional = dishRepository.findById(id);
        if (dishOptional.isPresent()) {
            Dish dish = dishOptional.get();
            if (dishDetails.getName() != null) {
                dish.setName(dishDetails.getName());
            }
            if (dishDetails.getDescription() != null) {
                dish.setDescription(dishDetails.getDescription());
            }
            if (dishDetails.getMealType() != null) {
                dish.setMealType(dishDetails.getMealType());
            }
            dish.setUpdatedAt(LocalDateTime.now());
            return dishRepository.save(dish);
        }
        return null;
    }

    public void deleteDish(Long id) {
        // Delete associated votes first
        Dish dish = dishRepository.findById(id).orElse(null);
        if (dish != null) {
            List<Vote> votes = voteRepository.findVotesByDish(id);
            voteRepository.deleteAll(votes);
        }
        dishRepository.deleteById(id);
    }

    public List<DishDTO> getDishesForToday(Long userId) {
        LocalDate today = LocalDate.now();
        List<Dish> dishes = dishRepository.findByMenuDate(today);
        
        return dishes.stream().map(dish -> {
            DishDTO dto = new DishDTO();
            dto.setId(dish.getId());
            dto.setName(dish.getName());
            dto.setMealType(dish.getMealType().toString());
            dto.setMenuDate(dish.getMenuDate());
            dto.setVoteCount(dish.getVoteCount());
            dto.setDescription(dish.getDescription());
            
            // Check if user has voted for this dish
            Optional<Vote> userVote = voteRepository.findByUserAndDishAndDate(userId, dish.getId(), today);
            dto.setHasUserVoted(userVote.isPresent());
            
            return dto;
        }).collect(Collectors.toList());
    }

    public List<DishDTO> getDishesForDate(LocalDate date, Long userId) {
        List<Dish> dishes = dishRepository.findByMenuDate(date);
        
        return dishes.stream().map(dish -> {
            DishDTO dto = new DishDTO();
            dto.setId(dish.getId());
            dto.setName(dish.getName());
            dto.setMealType(dish.getMealType().toString());
            dto.setMenuDate(dish.getMenuDate());
            dto.setVoteCount(dish.getVoteCount());
            dto.setDescription(dish.getDescription());
            
            // Check if user has voted for this dish
            Optional<Vote> userVote = voteRepository.findByUserAndDishAndDate(userId, dish.getId(), date);
            dto.setHasUserVoted(userVote.isPresent());
            
            return dto;
        }).collect(Collectors.toList());
    }

    public List<Dish> getDishByMealType(Dish.MealType mealType) {
        return dishRepository.findByMealType(mealType);
    }

    public List<Dish> getDishByMealTypeAndDate(LocalDate date, Dish.MealType mealType) {
        return dishRepository.findByMenuDateAndMealType(date, mealType);
    }
}
