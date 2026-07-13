package com.dio.task.gym.dto;

import java.time.LocalDateTime;

public record PhysicalAssessmentFilerDTO(
        Long id,
        double height,
        LocalDateTime dataDaAvaliacao,
        double weight
) {}