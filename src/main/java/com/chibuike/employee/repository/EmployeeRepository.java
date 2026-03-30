package com.chibuike.employee.repository;

import jakarta.validation.constraints.NotBlank;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import com.chibuike.employee.entity.Employee;

import java.util.List;
import java.util.UUID;

public interface EmployeeRepository extends JpaRepository<Employee, UUID> {

    boolean existsByemailAddress(@NotBlank(message = "Email address is required") String emailAddress);

    Page<Employee> findByDepartment(String department, Pageable pageable);
}
