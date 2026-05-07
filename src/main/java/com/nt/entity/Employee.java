package com.nt.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "employee1")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private long phNo;
    
    
	public Employee(int id, String name, long phNo) {
		super();
		this.id = id;
		this.name = name;
		this.phNo = phNo;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name=name;	
	}
	
	public long getPhNo() {
		return phNo;
	}
	public void setPhNo(long phNo) {
		this.phNo=phNo;	
	}
	
	
}
	

