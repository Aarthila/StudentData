package com.Student.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Student.Entity.StudentEntity;
import com.Student.Repository.StudentRepository;

@Repository
public class StudentDao {
	@Autowired
	StudentRepository sr;
	
	public String post(StudentEntity a)
	{
		sr.save(a);
		return "saved successfullly";
	}
	public List<StudentEntity> getAll()
	{
		return sr.findAll();
	}
	public String put(StudentEntity s, Integer a)
	{
		StudentEntity x=sr.findById(a).get();
		x.setName(s.getName());
		x.setRollNumber(s.getRollNumber());
		x.setGender(s.getGender());
		x.setAge(s.getAge());
		x.setCourse(s.getCourse());
		x.setAttendance(s.getAttendance());
		sr.save(x);
		return "Updated Successfully";
	}
	public String getdel(Integer a)
	{
		sr.deleteById(a);
		return "Deleted Successfully";
	}
	public String putRoll(StudentEntity s, Integer a)
	{
		StudentEntity x=sr.findById(a).get();
		x.setAttendance(s.getAttendance());;
		sr.save(x);
		return "Saved successfully";
	}
	public String getName(Integer a)
	{
		return sr.getName(a);
	}

}
