package com.dio.task.gym.service.contract;

import com.dio.task.gym.dto.PhysicalAssessmentDTO;
import com.dio.task.gym.dto.PhysicalAssessmentUpdateDTO;
import com.dio.task.gym.model.PhysicalAssessment;

import java.util.List;


public interface IPhysicalAssessmentService {


    PhysicalAssessment create(PhysicalAssessmentDTO dto);


    PhysicalAssessment get(Long id);


    List<PhysicalAssessment> getAll();


    PhysicalAssessment update(Long id, PhysicalAssessmentUpdateDTO physicalAssessmentUpdateDTO);


    void delete(Long id);
}
