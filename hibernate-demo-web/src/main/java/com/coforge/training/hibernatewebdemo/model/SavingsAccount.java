package com.coforge.training.hibernatewebdemo.model;

import com.coforge.training.hibernatewebdemo.model.Account;

import jakarta.persistence.Entity;

@Entity
public class SavingsAccount extends Account {
	private double intrestRate;

	public double getIntrestRate() {
		return intrestRate;
	}

	public void setIntrestRate(double intrestRate) {
		this.intrestRate = intrestRate;
	}
	
	

}
