package com.dio.task.gym.controller;

import com.dio.task.gym.dto.RegisterDTO;
import com.dio.task.gym.model.Register;
import com.dio.task.gym.service.RegisterService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/registers")
public class RegisterController {

    @Autowired
    private RegisterService registerService;

    @PostMapping
    public Register create(@Valid @RequestBody RegisterDTO registerDTO) {
        return registerService.create(registerDTO);
    }

    @GetMapping
    public List<Register> getAll(@RequestParam(value = "neighborhood", required = false) String neighborhood) {
        return registerService.getAll(neighborhood);
    }


}
