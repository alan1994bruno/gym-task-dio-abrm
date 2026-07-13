package com.dio.task.gym.dto;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

public record StudentAssessmentsDTO(
        Long id,
        String name,
        String cpf,
        String neighborhood,
        LocalDate birthDate,
        List<PhysicalAssessmentFilerDTO> physicalAssessments
) {}