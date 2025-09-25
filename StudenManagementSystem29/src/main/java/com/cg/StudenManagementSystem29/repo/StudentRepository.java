package com.cg.StudenManagementSystem29.repo;

import org.springframework.data.jpa.repository.JpaRepository;


import com.cg.StudenManagementSystem29.entity.Student;

public interface StudentRepository extends JpaRepository<Student,Long>{
	

}
