package com.chibuike.employee.dto;

import com.chibuike.employee.status.*;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
public class EmployeeResponseDto {
    private UUID employeeId;

    private String firstName;

    private String lastName;

    private String phoneNumber;

    private gender gender;

    private String emailAddress;

    private String department;

    private String jobTitle;

    private rank rank;


}
