package com.Student.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Global.ExceptionHandler.NumberNotFoundException;
import com.Student.Dao.StudentDao;
import com.Student.Entity.StudentEntity;

@Service
public class StudentService {
	@Autowired
	StudentDao sd;
	
	public String post(StudentEntity a) throws NumberNotFoundException
	{
		if(a.getAge()<18)
		{
			throw new NumberNotFoundException("Age Not Accepted");
		}
		else {
			return sd.post(a);
		}
	}
	public List<StudentEntity> getAll()
	{
		return sd.getAll();
	}
	public String put(StudentEntity s, Integer a)
	{
		return sd.put(s,a);
	}
	public String getdel(Integer a)
	{
		return sd.getdel(a);
	}
	public String putRoll(StudentEntity s, Integer a)
	{
		return sd.putRoll(s,a);
	}
	public String getName(Integer a)
	{
		return sd.getName(a);
	}

}
