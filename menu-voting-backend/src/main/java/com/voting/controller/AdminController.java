package com.voting.controller;

import com.voting.entity.Dish;
import com.voting.entity.VotingConstraint;
import com.voting.service.DishService;
import com.voting.service.VotingConstraintService;
import com.voting.config.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private DishService dishService;

    @Autowired
    private VotingConstraintService votingConstraintService;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    private boolean isAdmin(String token) {
        try {
            String jwtToken = token.substring(7);
            if (!jwtTokenProvider.validateToken(jwtToken)) {
                return false;
            }
            String role = jwtTokenProvider.getRoleFromJWT(jwtToken);
            return "ADMIN".equals(role);
        } catch (Exception e) {
            return false;
        }
    }

    @PostMapping("/dishes/create")
    public ResponseEntity<Dish> createDish(
            @RequestBody Dish dish,
            @RequestHeader("Authorization") String token) {
        if (!isAdmin(token)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        Dish createdDish = dishService.createDish(dish);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdDish);
    }

    @PutMapping("/dishes/{id}")
    public ResponseEntity<Dish> updateDish(
            @PathVariable Long id,
            @RequestBody Dish dishDetails,
            @RequestHeader("Authorization") String token) {
        if (!isAdmin(token)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        Dish updatedDish = dishService.updateDish(id, dishDetails);
        if (updatedDish != null) {
            return ResponseEntity.ok(updatedDish);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @DeleteMapping("/dishes/{id}")
    public ResponseEntity<Map<String, Object>> deleteDish(
            @PathVariable Long id,
            @RequestHeader("Authorization") String token) {
        if (!isAdmin(token)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        dishService.deleteDish(id);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Dish deleted successfully");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/dishes")
    public ResponseEntity<List<Dish>> getAllDishes(
            @RequestHeader("Authorization") String token) {
        if (!isAdmin(token)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        // This would require adding a method in DishService to get all dishes
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).build();
    }

    @PostMapping("/constraints/create")
    public ResponseEntity<VotingConstraint> createConstraint(
            @RequestBody VotingConstraint constraint,
            @RequestHeader("Authorization") String token) {
        if (!isAdmin(token)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        VotingConstraint createdConstraint = votingConstraintService.createConstraint(constraint);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdConstraint);
    }

    @PutMapping("/constraints/{id}")
    public ResponseEntity<VotingConstraint> updateConstraint(
            @PathVariable Long id,
            @RequestBody VotingConstraint constraintDetails,
            @RequestHeader("Authorization") String token) {
        if (!isAdmin(token)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        VotingConstraint updatedConstraint = votingConstraintService.updateConstraint(id, constraintDetails);
        if (updatedConstraint != null) {
            return ResponseEntity.ok(updatedConstraint);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @DeleteMapping("/constraints/{id}")
    public ResponseEntity<Map<String, Object>> deleteConstraint(
            @PathVariable Long id,
            @RequestHeader("Authorization") String token) {
        if (!isAdmin(token)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        votingConstraintService.deleteConstraint(id);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Constraint deleted successfully");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/results/{date}")
    public ResponseEntity<List<Dish>> getResultsForDate(
            @PathVariable String date,
            @RequestHeader("Authorization") String token) {
        if (!isAdmin(token)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        try {
            LocalDate localDate = LocalDate.parse(date);
            List<Dish> results = dishService.getDishByMealTypeAndDate(localDate, null);
            return ResponseEntity.ok(results);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
}
