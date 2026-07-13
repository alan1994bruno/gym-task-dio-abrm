package com.dio.task.gym.repository;


import com.dio.task.gym.model.Register;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;

@Repository
public interface RegisterRepository extends JpaRepository<Register, Long> {
    List<Register> findByStudentNeighborhood(String neighborhood);
}
