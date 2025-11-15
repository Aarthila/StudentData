package com.Student.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Student.Entity.StudentEntity;

public interface StudentRepository extends JpaRepository<StudentEntity,Integer>{
	
	@Query(value="SELECT name FROM studentdb.student WHERE roll_number=?1",nativeQuery=true)
	public String getName(Integer a);

}
