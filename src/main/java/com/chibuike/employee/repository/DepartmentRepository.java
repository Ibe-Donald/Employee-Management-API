package com.chibuike.employee.repository;

import com.chibuike.employee.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

    // To prevent duplicate department names
    Optional<Department> findByName(String name);
}