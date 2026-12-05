package com.sample.models;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString


public class Employee {
	
	private int id;
	private String name;
	private int age;
	private String city;
	private String designation;
	private double salary;
	
}
