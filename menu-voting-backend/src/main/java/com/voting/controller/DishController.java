package com.voting.controller;

import com.voting.dto.DishDTO;
import com.voting.entity.Dish;
import com.voting.service.DishService;
import com.voting.config.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/dishes")
public class DishController {

    @Autowired
    private DishService dishService;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @GetMapping
    public ResponseEntity<List<DishDTO>> getDishesForToday(
            @RequestHeader("Authorization") String token) {
        try {
            String jwtToken = token.substring(7);
            Long userId = jwtTokenProvider.getUserIdFromJWT(jwtToken);
            List<DishDTO> dishes = dishService.getDishesForToday(userId);
            return ResponseEntity.ok(dishes);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    @GetMapping("/date/{date}")
    public ResponseEntity<List<DishDTO>> getDishesForDate(
            @PathVariable String date,
            @RequestHeader("Authorization") String token) {
        try {
            String jwtToken = token.substring(7);
            Long userId = jwtTokenProvider.getUserIdFromJWT(jwtToken);
            LocalDate localDate = LocalDate.parse(date);
            List<DishDTO> dishes = dishService.getDishesForDate(localDate, userId);
            return ResponseEntity.ok(dishes);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<DishDTO> getDishById(@PathVariable Long id) {
        Optional<Dish> dish = dishService.getDishById(id);
        if (dish.isPresent()) {
            DishDTO dto = new DishDTO();
            Dish d = dish.get();
            dto.setId(d.getId());
            dto.setName(d.getName());
            dto.setMealType(d.getMealType().toString());
            dto.setMenuDate(d.getMenuDate());
            dto.setVoteCount(d.getVoteCount());
            dto.setDescription(d.getDescription());
            return ResponseEntity.ok(dto);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}
