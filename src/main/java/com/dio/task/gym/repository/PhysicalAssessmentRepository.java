package com.dio.task.gym.repository;

import com.dio.task.gym.model.PhysicalAssessment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository
public interface PhysicalAssessmentRepository extends JpaRepository<PhysicalAssessment, Long> {

}
