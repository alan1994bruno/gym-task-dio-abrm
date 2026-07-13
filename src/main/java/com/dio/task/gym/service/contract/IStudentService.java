package com.dio.task.gym.service.contract;

import com.dio.task.gym.dto.StudentAssessmentsDTO;
import com.dio.task.gym.dto.StudentDTO;
import com.dio.task.gym.dto.StudentUpdateDTO;
import com.dio.task.gym.model.PhysicalAssessment;
import com.dio.task.gym.model.Student;

import java.util.List;

public interface IStudentService {

    Student create(StudentDTO studentDTO);
    Student get(Long id);
    List<Student> getAll(String birthDate);
    Student update(Long id, StudentUpdateDTO studentUpdateDTO);
    void delete(Long id);
    StudentAssessmentsDTO getAllPhysicalAssessmentId(Long id);
}
