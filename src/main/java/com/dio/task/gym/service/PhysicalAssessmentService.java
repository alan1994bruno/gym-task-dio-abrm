package com.dio.task.gym.service;

import com.dio.task.gym.dto.PhysicalAssessmentDTO;
import com.dio.task.gym.dto.PhysicalAssessmentUpdateDTO;
import com.dio.task.gym.model.PhysicalAssessment;
import com.dio.task.gym.model.Student;
import com.dio.task.gym.repository.PhysicalAssessmentRepository;
import com.dio.task.gym.repository.StudentRepository;
import com.dio.task.gym.service.contract.IPhysicalAssessmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PhysicalAssessmentService implements IPhysicalAssessmentService {

    @Autowired
    private PhysicalAssessmentRepository physicalAssessmentRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public PhysicalAssessment create(PhysicalAssessmentDTO dto) {
        PhysicalAssessment physicalAssessment=new PhysicalAssessment();
        physicalAssessment.setHeight(dto.getHeight());
        physicalAssessment.setWeight(dto.getWeight());
        Student student =studentRepository.getReferenceById(dto.getStudentId());
        physicalAssessment.setStudent(student);
        return physicalAssessmentRepository.save(physicalAssessment);
    }

    @Override
    public PhysicalAssessment get(Long id) {
        return physicalAssessmentRepository.getReferenceById(id);
    }

    @Override
    public List<PhysicalAssessment> getAll() {
        return physicalAssessmentRepository.findAll();
    }

    @Override
    public PhysicalAssessment update(Long id, PhysicalAssessmentUpdateDTO physicalAssessmentUpdateDTO) {
        PhysicalAssessment physicalAssessment = physicalAssessmentRepository.getReferenceById(id);
        physicalAssessment.setHeight(physicalAssessment.getHeight());
        physicalAssessment.setWeight(physicalAssessment.getHeight());
        return physicalAssessmentRepository.save(physicalAssessment);
    }

    @Override
    public void delete(Long id) {
        physicalAssessmentRepository.deleteById(id);
    }
}
