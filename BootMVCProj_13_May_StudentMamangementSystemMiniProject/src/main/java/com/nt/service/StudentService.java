package com.nt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.model.Student;
import com.nt.repository.StudentRepo;

@Service
public class StudentService {

	@Autowired
	private StudentRepo repo;

	public Student insert(Student student) {
		return repo.save(student);
	}

	public List<Student> get() {
		return repo.findAll();
	}
	
	public Student getById(Long id) {
		return repo.getReferenceById(id);
	}
}
