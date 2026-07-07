package com.nt.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name="Student_1")
@AllArgsConstructor
@NoArgsConstructor
public class Student {
	
	@Id
	private Long id;
	private String name;
	private String email;
	private String courses;
}
