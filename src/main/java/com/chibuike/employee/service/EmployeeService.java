package com.chibuike.employee.service;

import com.chibuike.employee.dto.EmployeeRequestDto;
import com.chibuike.employee.dto.EmployeeResponseDto;
import com.chibuike.employee.dto.EmployeePatchRequestDto;
import com.chibuike.employee.entity.Employee;
import com.chibuike.employee.entity.Department; // New Entity
import com.chibuike.employee.exception.EmployeeEmailException;
import com.chibuike.employee.exception.ResourceNotFoundException;
import com.chibuike.employee.repository.EmployeeRepository;
import com.chibuike.employee.repository.DepartmentRepository; // New Repository

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeService(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    // CONVERT ENTITY TO DTO
    private EmployeeResponseDto convertToDto(Employee employee) {
        EmployeeResponseDto dto = new EmployeeResponseDto();
        dto.setEmployeeId(employee.getEmployeeId());
        dto.setFirstName(employee.getFirstName());
        dto.setLastName(employee.getLastName());
        dto.setEmailAddress(employee.getEmailAddress());
        dto.setDepartment(String.valueOf(employee.getDepartment()));

        // Map the department name from the related Department entity
        if (employee.getDepartment() != null) {
            dto.setDepartment(employee.getDepartment().getName());
        }

        dto.setJobTitle(employee.getJobTitle());
        dto.setPhoneNumber(employee.getPhoneNumber());
        dto.setGender(employee.getGender());
        dto.setRank(employee.getRank());
        return dto;
    }

    //REGISTER EMPLOYEE
    @Transactional
    public EmployeeResponseDto registeremployee(EmployeeRequestDto dto) {
        if (employeeRepository.existsByEmailAddress(dto.getEmailAddress())) {
            throw new EmployeeEmailException("This Employee email is already registered");
        }

        // Find the Department entity by ID
        Department department = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department ID " + dto.getDepartmentId() + " not found"));

        Employee employee = new Employee();
        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setPhoneNumber(dto.getPhoneNumber());
        employee.setGender(dto.getGender());
        employee.setEmailAddress(dto.getEmailAddress());
        employee.setJobTitle(dto.getJobTitle());
        employee.setRank(dto.getRank());

        // Link the relationship
        employee.setDepartment(department);

        Employee savedEmployee = employeeRepository.save(employee);
        return convertToDto(savedEmployee);
    }

    //GET ALL EMPLOYEES (Handles Pagination & Sorting automatically)
    public Page<EmployeeResponseDto> fetchEmployees(Pageable pageable) {
        // Pageable contains page, size, and sort (e.g. ?sort=lastName,asc)
        return employeeRepository.findAll(pageable)
                .map(this::convertToDto);
    }

    //FILTER BY DEPARTMENT NAME (Handles Pagination & Sorting)
    public Page<EmployeeResponseDto> getEmployeesByDepartment(String deptName, Pageable pageable) {
        return employeeRepository.findByDepartmentName(deptName, pageable)
                .map(this::convertToDto);
    }

    //GET EMPLOYEE BY ID
    public EmployeeResponseDto getUserbyId(UUID id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee with " + id + " not found"));
        return convertToDto(employee);
    }

    //FULL UPDATE
    @Transactional
    public EmployeeResponseDto updateEmployeeFull(UUID id, EmployeeRequestDto dto) {
        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        Department department = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));

        existingEmployee.setFirstName(dto.getFirstName());
        existingEmployee.setLastName(dto.getLastName());
        existingEmployee.setGender(dto.getGender());
        existingEmployee.setPhoneNumber(dto.getPhoneNumber());
        existingEmployee.setEmailAddress(dto.getEmailAddress());
        existingEmployee.setJobTitle(dto.getJobTitle());
        existingEmployee.setRank(dto.getRank());
        existingEmployee.setDepartment(department);

        return convertToDto(employeeRepository.save(existingEmployee));
    }

    //PARTIAL UPDATE
    @Transactional
    public EmployeeResponseDto updateEmployeePartial(UUID id, EmployeePatchRequestDto dto) {
        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        if (dto.getFirstName() != null) existingEmployee.setFirstName(dto.getFirstName());
        if (dto.getLastName() != null) existingEmployee.setLastName(dto.getLastName());
        if (dto.getEmailAddress() != null) existingEmployee.setEmailAddress(dto.getEmailAddress());
        if (dto.getPhoneNumber() != null) existingEmployee.setPhoneNumber(dto.getPhoneNumber());
        if (dto.getJobTitle() != null) existingEmployee.setJobTitle(dto.getJobTitle());

        // Special handling for Department ID in partial update
        if (dto.getDepartmentId() != null) {
            Department department = departmentRepository.findById(dto.getDepartmentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Department not found"));
            existingEmployee.setDepartment(department);
        }

        return convertToDto(employeeRepository.save(existingEmployee));
    }

    //DELETE EMPLOYEE
    @Transactional
    public void deleteEmployee(UUID id) {
        if (!employeeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Employee not found");
        }
        employeeRepository.deleteById(id);
    }
}