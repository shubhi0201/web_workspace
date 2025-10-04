package com.coforge.training.hibernatewebdemo.model;

import com.coforge.training.hibernatewebdemo.model.Account;

import jakarta.persistence.Entity;

@Entity
public class CurrentAccount extends Account {

	private double overdraftLimit;

	public double getOverdraftLimit() {
		return overdraftLimit;
	}

	public void setOverdraftLimit(double overdraftLimit) {
		this.overdraftLimit = overdraftLimit;
	}
	
}
