package com.dio.task.gym.service;

import com.dio.task.gym.dto.RegisterDTO;
import com.dio.task.gym.model.Register;
import com.dio.task.gym.model.Student;
import com.dio.task.gym.repository.RegisterRepository;
import com.dio.task.gym.repository.StudentRepository;
import com.dio.task.gym.service.contract.IRegisterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegisterService implements IRegisterService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private RegisterRepository registerRepository;

    @Override
    public Register create(RegisterDTO registerDTO) {
        Register register=new Register();
        Student student = studentRepository.getReferenceById(registerDTO.getAlunoId());
        register.setStudent(student);
        return registerRepository.save(register);
    }

    @Override
    public Register get(Long id) {
        return registerRepository.getReferenceById(id);
    }

    @Override
    public List<Register> getAll(String neighborhood) {
        if(neighborhood==null || neighborhood.isEmpty()) {
            return registerRepository.findAll();
        }
        return registerRepository.findByStudentNeighborhood(neighborhood);
    }

    @Override
    public void delete(Long id) {
        registerRepository.deleteById(id);
    }
}
