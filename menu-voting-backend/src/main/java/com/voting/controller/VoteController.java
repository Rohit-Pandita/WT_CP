package com.voting.controller;

import com.voting.entity.Dish;
import com.voting.entity.Vote;
import com.voting.entity.User;
import com.voting.service.VotingService;
import com.voting.service.AuthService;
import com.voting.config.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/votes")
public class VoteController {

    @Autowired
    private VotingService votingService;

    @Autowired
    private AuthService authService;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @PostMapping("/cast")
    public ResponseEntity<Map<String, Object>> castVote(
            @RequestBody Map<String, Object> request,
            @RequestHeader("Authorization") String token) {
        try {
            String jwtToken = token.substring(7);
            if (!jwtTokenProvider.validateToken(jwtToken)) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
            }

            Long userId = jwtTokenProvider.getUserIdFromJWT(jwtToken);
            Optional<User> userOptional = authService.getUserById(userId);

            if (userOptional.isEmpty()) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
            }

            Long dishId = Long.parseLong(request.get("dishId").toString());
            LocalDate voteDate = LocalDate.now();

            int result = votingService.castVote(userOptional.get(), dishId, voteDate);

            Map<String, Object> response = new HashMap<>();
            if (result == 1) {
                response.put("success", true);
                response.put("message", "Vote cast successfully");
                return ResponseEntity.ok(response);
            } else if (result == 0) {
                response.put("success", false);
                response.put("message", "You have already voted for this meal today");
                return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
            } else {
                response.put("success", false);
                response.put("message", "Dish not found");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/remove/{voteId}")
    public ResponseEntity<Map<String, Object>> removeVote(
            @PathVariable Long voteId,
            @RequestHeader("Authorization") String token) {
        try {
            String jwtToken = token.substring(7);
            if (!jwtTokenProvider.validateToken(jwtToken)) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
            }

            boolean result = votingService.removeVote(voteId);
            Map<String, Object> response = new HashMap<>();

            if (result) {
                response.put("success", true);
                response.put("message", "Vote removed successfully");
                return ResponseEntity.ok(response);
            } else {
                response.put("success", false);
                response.put("message", "Vote not found");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/check/{mealType}")
    public ResponseEntity<Map<String, Object>> checkUserVote(
            @PathVariable String mealType,
            @RequestHeader("Authorization") String token) {
        try {
            String jwtToken = token.substring(7);
            if (!jwtTokenProvider.validateToken(jwtToken)) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
            }

            Long userId = jwtTokenProvider.getUserIdFromJWT(jwtToken);
            Optional<User> userOptional = authService.getUserById(userId);

            if (userOptional.isEmpty()) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
            }

            Dish.MealType meal = Dish.MealType.valueOf(mealType.toUpperCase());
            boolean hasVoted = votingService.hasUserVotedForMeal(userOptional.get(), meal, LocalDate.now());

            Map<String, Object> response = new HashMap<>();
            response.put("hasVoted", hasVoted);
            response.put("mealType", mealType);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
