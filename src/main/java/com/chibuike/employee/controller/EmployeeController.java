package com.chibuike.employee.controller;

import com.chibuike.employee.dto.EmployeePatchRequestDto;
import com.chibuike.employee.dto.EmployeeRequestDto;
import com.chibuike.employee.dto.EmployeeResponseDto;
import com.chibuike.employee.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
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
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeeResponseDto registerEmployee(@RequestBody @Valid EmployeeRequestDto dto){
        return employeeService.registeremployee(dto);
    }


     //Unified Get All & Filter by Department
     //Using Pageable allows: ?page=0&size=10&sort=firstName,asc

    @GetMapping
    public Page<EmployeeResponseDto> getEmployees(
            @RequestParam(required = false) String dept,
            @PageableDefault(size = 10) Pageable pageable) {

        if (dept != null && !dept.isBlank()) {
            return employeeService.getEmployeesByDepartment(dept, pageable);
        }
        return employeeService.fetchEmployees(pageable);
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
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEmployee(@PathVariable UUID id){
        employeeService.deleteEmployee(id);
    }
}