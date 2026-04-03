package com.voting.dto;

import com.voting.entity.Dish;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DishDTO {
    private Long id;
    private String name;
    private String mealType;
    private LocalDate menuDate;
    private Integer voteCount;
    private String description;
    private Boolean hasUserVoted;
}
