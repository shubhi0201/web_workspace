package com.coforge.training.shopstop.bean;

public class Cube {
	private int num;

	public Cube() {
		
	}
//generaye getters and setters
	public int getNum() {
		return num*num*num;
	}

	public void setNum(int num) {
		this.num = num;
	}
	

}
