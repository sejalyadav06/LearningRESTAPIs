package com.SpringBoot.LearningRESTAPIs.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
// Using DTO class for receive student data from client request
@Data //from Lombok automatically generates getters, setters, toString(), equals(), and hashCode() methods, reducing boilerplate code.
public class AddStudentRequestDto  {
@NotBlank(message = "Name is Required")
@Size(min = 3,max = 30,message = "Name should be of length 3 to 30 characters")
private String name;
//used to checks whether the email format is valid
@Email
@NotBlank(message = "Email is Required")
private String email;


}
