package org.in.singlerecord.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="employees")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {
	@Id
	@Column(name="emp_id")
	private int id;
	@Column(name="emp_name")
	private String email;
	@Column(name="emp_age")
	private int age;
	@Column(name="emp_qual")
	private String qual;
	
	

}
