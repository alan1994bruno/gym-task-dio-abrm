package com.dio.task.gym.service;


import com.dio.task.gym.dto.PhysicalAssessmentFilerDTO;
import com.dio.task.gym.dto.StudentAssessmentsDTO;
import com.dio.task.gym.dto.StudentDTO;
import com.dio.task.gym.dto.StudentUpdateDTO;
import com.dio.task.gym.model.PhysicalAssessment;
import com.dio.task.gym.model.Student;
import com.dio.task.gym.repository.StudentRepository;
import com.dio.task.gym.service.contract.IStudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
@Service
public class StudentService implements IStudentService {

    @Autowired
    private StudentRepository studentRepository;


    @Override
    public Student create(StudentDTO studentDTO) {
        Student student = new Student();
        student.setName(studentDTO.getName());
        student.setCpf(studentDTO.getCpf());
        student.setNeighborhood(studentDTO.getNeighborhood());
        student.setBirthDate(studentDTO.getBirthDate());
        return studentRepository.save(student);
    }

    @Override
    public Student get(Long id) {
        return studentRepository.getReferenceById(id);
    }

    @Override
    public List<Student> getAll(String birthDate) {
        if(birthDate==null  || birthDate.isEmpty())
        {
            return studentRepository.findAll();
        }
        return studentRepository.findByBirthDate(LocalDate.parse(birthDate, DateTimeFormatter.ISO_LOCAL_DATE));
    }

    @Override
    public Student update(Long id, StudentUpdateDTO studentUpdateDTO) {
        Student student = studentRepository.getReferenceById(id);
        student.setName(studentUpdateDTO.getName());
        student.setCpf(studentUpdateDTO.getCpf());
        student.setNeighborhood(studentUpdateDTO.getNeighborhood());
        student.setBirthDate(studentUpdateDTO.getBirthDate());
        return studentRepository.save(student);
    }

    @Override
    public void delete(Long id) {
        studentRepository.deleteById(id);
    }

    @Override
    public StudentAssessmentsDTO getAllPhysicalAssessmentId(Long id) {
        Student student= studentRepository.getReferenceById(id);
        List<PhysicalAssessment> list= student.getPhysicalAssessments();
        List<PhysicalAssessmentFilerDTO> listPhysicalAssessmentFilerDTO= list.stream().map(v->new PhysicalAssessmentFilerDTO(v.getId(),v.getHeight(),v.getDataDaAvaliacao(),v.getWeight())).toList();
        return new StudentAssessmentsDTO(student.getId(),student.getName(),student.getCpf(),student.getNeighborhood(),student.getBirthDate(), listPhysicalAssessmentFilerDTO);
    }
}
