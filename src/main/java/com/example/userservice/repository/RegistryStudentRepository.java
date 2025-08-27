package com.example.userservice.repository;

import com.example.userservice.entity.RegistryStudent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RegistryStudentRepository extends JpaRepository<RegistryStudent, Long> {
    Optional<RegistryStudent> findByStudentCode(String studentCode);
}
