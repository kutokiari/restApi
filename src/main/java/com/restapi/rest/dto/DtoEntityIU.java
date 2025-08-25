package com.restapi.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;
import javax.validation.constraints.*;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DtoEntityIU {

    @NotNull(message = "TCKN cannot be null")
    @NotEmpty(message = "TCKN cannot be empty.")
    @Size(min = 11, max = 11, message = "TCKN must be 11 characters.")
    private String tckn;

    @NotNull(message = "First name cannot be null")
    @NotEmpty(message = "First name cannot be empty.")
    @Size(min = 3, max = 25, message = "First name must be between 3 and 25 characters.")
    private String firstName;

    @NotNull(message = "Last name cannot be null")
    @NotEmpty(message = "Last name cannot be empty.")
    @Size(min = 2, max = 25, message = "Last name must be between 2 and 25 characters.")
    private String lastName;

    @NotNull(message = "Date of birth cannot be null")
    @NotEmpty(message = "Date of birth cannot be empty.")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private Date dateOfBirth;

    @NotNull(message = "Place of birth cannot be null")
    @NotEmpty(message = "Place of birth cannot be empty.")
    @Size(max = 25, message = "Place of Birth cannot exceed 25 characters.")
    private String placeOfBirth;

    @NotNull(message = "Gender cannot be null")
    @NotEmpty(message = "Gender cannot be empty.")
    private String gender;

    @NotNull(message = "Status cannot be null")
    @NotEmpty(message = "Status cannot be empty.")
    private String status;

    @NotNull(message = "Phone number cannot be null")
    @NotEmpty(message = "Phone number cannot be empty.")
    @Size(min = 10, max = 10, message = "Phone number must be 10 characters.")
    private String phoneNumber;

    @NotNull(message = "Email cannot be null")
    @NotEmpty(message = "Email cannot be empty.")
    @Email(message = "Email should be of correct form.")
    private String email;

    @NotNull(message = "Address cannot be null")
    @NotEmpty(message = "Address cannot be empty.")
    @Size(max = 100, message = "Address cannot exceed 100 characters.")
    private String address;

    private String workplace;

    @NotNull(message = "Citizenship cannot be null")
    @NotEmpty(message = "Citizenship cannot be empty.")
    @Size(max = 25, message = "Citizenship cannot exceed 25 characters.")
    private String citizenship;
}
