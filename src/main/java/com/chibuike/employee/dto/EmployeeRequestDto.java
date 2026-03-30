package com.chibuike.employee.dto;

import com.chibuike.employee.status.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class EmployeeRequestDto {

    @NotBlank(message = "First name is required")
    private String firstName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "\\d{11}", message = "Phone number must be 11 digits")
    private String phoneNumber;

    @NotNull(message = "Gender cannot be null")
    private gender gender;

    @NotBlank(message = "Email address is required")
    @Email(message = "A valid email is required")
    private String emailAddress;

    @NotNull(message = "Department ID is required")
    private Long departmentId;

    @NotBlank(message = "Job title is required")
    private String jobTitle;

    @NotNull(message = "Rank cannot be null")
    private rank rank;

}
