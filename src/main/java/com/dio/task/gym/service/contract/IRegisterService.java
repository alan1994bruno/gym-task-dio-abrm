package com.dio.task.gym.service.contract;


import com.dio.task.gym.dto.RegisterDTO;
import com.dio.task.gym.model.Register;

import java.util.List;

public interface IRegisterService {

    Register create(RegisterDTO registerDTO);

    Register get(Long id);

    List<Register> getAll(String neighborhood);

    void delete(Long id);

}
