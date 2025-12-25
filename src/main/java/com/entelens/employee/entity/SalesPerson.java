package com.entelens.employee.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("SALESPERSON")
public class SalesPerson extends Employee {
	
	private Double commission;

    public SalesPerson(String id, String firstName, String middleName, String lastName, Double salary,
			Boolean appraisalFlag, double commission) {
		super(id, firstName, middleName, lastName, salary, appraisalFlag);
		// TODO Auto-generated constructor stub
	}
    
	public Double getCommission() {
		return commission;
	}

	public void setCommission(Double commission) {
		this.commission = commission;
	}

    // getters/setters
}
