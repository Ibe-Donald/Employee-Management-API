package com.chibuike.employee.dto;

import com.chibuike.employee.status.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class EmployeePatchRequestDto {

    private String firstName;

    private String lastName;

    @Pattern(regexp = "\\d{11}", message = "Phone number must be 11 digits")
    private String phoneNumber;

    private gender gender;

    private rank rank;

    @Email(message = "A valid email is required")
    private String emailAddress;

    private String department;

    private String jobTitle;


}
