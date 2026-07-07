package com.nt.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nt.model.Student;

@Repository
public interface StudentRepo extends JpaRepository<Student, Long>{

}
