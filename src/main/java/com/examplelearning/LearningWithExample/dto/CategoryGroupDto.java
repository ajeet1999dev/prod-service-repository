package com.examplelearning.LearningWithExample.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryGroupDto {
    private String category;
    private Long totalCount;
}
