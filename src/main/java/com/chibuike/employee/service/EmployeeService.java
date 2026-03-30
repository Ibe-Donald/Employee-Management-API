package com.chibuike.employee.service;

import com.chibuike.employee.dto.EmployeeRequestDto;
import com.chibuike.employee.dto.EmployeeResponseDto;
import com.chibuike.employee.dto.EmployeePatchRequestDto;
import com.chibuike.employee.entity.Employee;
import com.chibuike.employee.exception.EmployeeEmailException;
import com.chibuike.employee.exception.ResourceNotFoundException;
import com.chibuike.employee.repository.EmployeeRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository){
        this.employeeRepository = employeeRepository;
    }

    // -- CONVERT ENTITY TO DTO --
    private EmployeeResponseDto convertToDto(Employee employee){
        EmployeeResponseDto dto = new EmployeeResponseDto();
        dto.setEmployeeId(employee.getEmployeeId());
        dto.setFirstName(employee.getFirstName());
        dto.setLastName(employee.getLastName());
        dto.setEmailAddress(employee.getEmailAddress());
        dto.setDepartment(employee.getDepartment());
        dto.setJobTitle(employee.getJobTitle());
        dto.setPhoneNumber(employee.getPhoneNumber());
        dto.setGender(employee.getGender());
        dto.setRank(employee.getRank());
        return dto;
    }

    // -- REGISTER EMPLOYEE --
    public EmployeeResponseDto registeremployee(EmployeeRequestDto dto) {

        if(employeeRepository.existsByemailAddress(dto.getEmailAddress())){
            throw new EmployeeEmailException("This Employee email is already registered");
        }

        Employee employee = new Employee();
        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setPhoneNumber(dto.getPhoneNumber());
        employee.setGender(dto.getGender());
        employee.setEmailAddress(dto.getEmailAddress());
        employee.setDepartment(dto.getDepartment());
        employee.setJobTitle(dto.getJobTitle());
        employee.setRank(dto.getRank());

        Employee savedEmployee = employeeRepository.save(employee);

        return convertToDto(savedEmployee);
    }

    // -- GET ALL EMPLOYEES --
    public Page<EmployeeResponseDto> fetchEmployees(int pageNumber, int pageSize){

        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        Page<Employee> employees = employeeRepository.findAll(pageable);

        List<EmployeeResponseDto> dtoList = employees.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());

        return new PageImpl<>(dtoList, pageable, employees.getTotalElements());
    }

    // -- GET EMPLOYEE BY ID --
    public EmployeeResponseDto getUserbyId(UUID id){
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee with " + id + " not found in the DB"));

        return convertToDto(employee);
    }

    // -- FILTER EMPLOYEES BY DEPARTMENT --
    public Page<EmployeeResponseDto> getEmployeeByDepartment(String department, int pageNumber, int pageSize){
        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        Page<Employee> employees = employeeRepository.findByDepartment(department, pageable);

        List<EmployeeResponseDto> dtoList = employees.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());

        return new PageImpl<>(dtoList, pageable, employees.getTotalElements());
    }

    // -- FULL UPDATE --
    public EmployeeResponseDto updateEmployeeFull(UUID id, EmployeeRequestDto dto){
        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee with " + id + " not found in the DB"));

        existingEmployee.setFirstName(dto.getFirstName());
        existingEmployee.setLastName(dto.getLastName());
        existingEmployee.setGender(dto.getGender());
        existingEmployee.setPhoneNumber(dto.getPhoneNumber());
        existingEmployee.setEmailAddress(dto.getEmailAddress());
        existingEmployee.setDepartment(dto.getDepartment());
        existingEmployee.setJobTitle(dto.getJobTitle());
        existingEmployee.setRank(dto.getRank());

        Employee updatedEmployee = employeeRepository.save(existingEmployee);

        return convertToDto(updatedEmployee);
    }

    // -- PARTIAL UPDATE --
    public EmployeeResponseDto updateEmployeePartial(UUID id, EmployeePatchRequestDto dto){
        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee with " + id + " not found in the DB"));

        if(dto.getFirstName() != null) existingEmployee.setFirstName(dto.getFirstName());
        if(dto.getLastName() != null) existingEmployee.setLastName(dto.getLastName());
        if(dto.getEmailAddress() != null) existingEmployee.setEmailAddress(dto.getEmailAddress());
        if(dto.getPhoneNumber() != null) existingEmployee.setPhoneNumber(dto.getPhoneNumber());
        if(dto.getDepartment() != null) existingEmployee.setDepartment(dto.getDepartment());
        if(dto.getGender() != null) existingEmployee.setGender(dto.getGender());
        if(dto.getJobTitle() != null) existingEmployee.setJobTitle(dto.getJobTitle());

        Employee updatedEmployee = employeeRepository.save(existingEmployee);

        return convertToDto(updatedEmployee);
    }

    // -- DELETE EMPLOYEE --
    public void deleteEmployee(UUID id){
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee with " + id + " not found in the DB"));
        employeeRepository.delete(employee);
    }


}