package com.entelens.employee.entity;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "emp_type")
public class Employee {

	@Id
	@Pattern(
			regexp = "EMP[0-9]{4}",
			message = "Employee ID must be in format EMP1234"
			)
	private String employeeId;

	@NotBlank(message = "First name is mandatory")
	@Size(min = 2, max = 30)
	private String firstName;

	@Size(max = 30)
	private String middleName; // optional

	@NotBlank(message = "Last name is mandatory")
	@Size(min = 2, max = 30)
	private String lastName;

	@NotNull
	@Min(1000)
	@Max(1000000)
	private Double salary;

	@Column(nullable = false)
	private boolean appraisalFlag = false;

	 
	// getters & setters
	public String getEmployeeId() {
		return employeeId;
	}


	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}


	public String getFirstName() {
		return firstName;
	}


	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}


	public String getMiddleName() {
		return middleName;
	}


	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}


	public String getLastName() {
		return lastName;
	}


	public void setLastName(String lastName) {
		this.lastName = lastName;
	}


	public Double getSalary() {
		return salary;
	}

	public void setSalary(Double salary) {
		this.salary = salary;
	}


	public Boolean getAppraisalFlag() {
		return appraisalFlag;
	}


	public void setAppraisalFlag(Boolean appraisalFlag) {
		this.appraisalFlag = appraisalFlag;
	}



}
