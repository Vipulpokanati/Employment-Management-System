package com.vipul.restapi.data;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private long id;
	 @NotNull(message = "Name cannot be null")
	    @Size(min = 1, max = 100, message = "Name must be between 1 and 100 characters")
	    private String name;

	    @NotNull(message = "Gender cannot be null")
	    @Pattern(regexp = "^(Male|Female)$", message = "Gender must be either 'Male' or 'Female'")
	    private String gender;

	    @NotNull(message = "Salary cannot be null")
	    @Min(value = 0, message = "Salary must be greater than or equal to 0")
	    private double salary;

	    @NotNull(message = "Department cannot be null")
	    @Size(min = 1, max = 50, message = "Department must be between 1 and 50 characters")
	    private String department;

	    @NotNull(message = "Email cannot be null")
	    @Email(message = "Email must be a valid email address")
	    private String email;

}
