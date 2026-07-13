package com.dio.task.gym.controller;

import com.dio.task.gym.dto.PhysicalAssessmentDTO;
import com.dio.task.gym.model.PhysicalAssessment;
import com.dio.task.gym.repository.PhysicalAssessmentRepository;
import com.dio.task.gym.service.PhysicalAssessmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/physical-assessments")
public class PhysicalAssessmentController {

    @Autowired
    private PhysicalAssessmentService physicalAssessmentService;

    @PostMapping
    public PhysicalAssessment create(@RequestBody PhysicalAssessmentDTO physicalAssessmentDTO) {
        return physicalAssessmentService.create(physicalAssessmentDTO);
    }

    @GetMapping
    public List<PhysicalAssessment> getAll(){
        return physicalAssessmentService.getAll();
    }


}
