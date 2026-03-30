package com.chibuike.employee.controller;

import com.chibuike.employee.dto.EmployeePatchRequestDto;
import com.chibuike.employee.dto.EmployeeRequestDto;
import com.chibuike.employee.dto.EmployeeResponseDto;
import com.chibuike.employee.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService){
        this.employeeService = employeeService;
    }

    // Register Employee
    @PostMapping
    public EmployeeResponseDto registerEmployee(@RequestBody @Valid EmployeeRequestDto dto){
        return employeeService.registeremployee(dto);
    }

    // Get all employees with pagination
    @GetMapping
    public Page<EmployeeResponseDto> getAllEmployees(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {

        return employeeService.fetchEmployees(pageNumber, pageSize);
    }

    // Get employee by ID
    @GetMapping("/{id}")
    public EmployeeResponseDto getEmployeeById(@PathVariable UUID id){
        return employeeService.getUserbyId(id);
    }

    // Full update (PUT)
    @PutMapping("/{id}")
    public EmployeeResponseDto updateEmployee(
            @PathVariable UUID id,
            @RequestBody @Valid EmployeeRequestDto dto) {

        return employeeService.updateEmployeeFull(id, dto);
    }

    // Partial update (PATCH)
    @PatchMapping("/{id}")
    public EmployeeResponseDto partialUpdateEmployee(
            @PathVariable UUID id,
            @RequestBody @Valid EmployeePatchRequestDto dto) {

        return employeeService.updateEmployeePartial(id, dto);
    }

    // Delete Employee
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable UUID id){
        employeeService.deleteEmployee(id);
        return "Employee deleted successfully";
    }

    // Filter Employee by Department
    @GetMapping("/department")
    public Page<EmployeeResponseDto> getEmployeeByDepartment(
            @RequestParam String department,
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize) {

        return employeeService.getEmployeeByDepartment(department, pageNumber, pageSize);
    }
}