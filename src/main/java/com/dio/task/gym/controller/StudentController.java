package com.dio.task.gym.controller;

import com.dio.task.gym.dto.StudentAssessmentsDTO;
import com.dio.task.gym.dto.StudentDTO;
import com.dio.task.gym.dto.StudentUpdateDTO;
import com.dio.task.gym.model.PhysicalAssessment;
import com.dio.task.gym.model.Student;
import com.dio.task.gym.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    public StudentService studentService;

    @PostMapping
    public Student create(@Valid @RequestBody StudentDTO studentDTO) {
        return studentService.create(studentDTO);
    }

    @PutMapping("{id}")
    public Student update(@PathVariable Long id,@Valid @RequestBody StudentUpdateDTO studentUpdateDTO) {
        return studentService.update(id,studentUpdateDTO);
    }

    @GetMapping("/avaliacoes/{id}")
    public StudentAssessmentsDTO getAllAvaliacaoFisicaId(@PathVariable Long id) {
        return studentService.getAllPhysicalAssessmentId(id);
    }


    @GetMapping
    public List<Student> getAll(@RequestParam(value = "birthDate", required = false)
                              String birthDate){
        return studentService.getAll(birthDate);
    }

    @GetMapping({"/{id}"})
    public Student getById(@PathVariable Long id){
        return studentService.get(id);
    }

    @DeleteMapping({"/{id}"})
    public void deleteById(@PathVariable Long id) {
        studentService.delete(id);
    }


}
