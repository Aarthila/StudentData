package com.Student.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Global.ExceptionHandler.NumberNotFoundException;
import com.Student.Entity.StudentEntity;
import com.Student.Service.StudentService;

@RestController
@RequestMapping("/stu/api")
public class StudentController {
	@Autowired
	StudentService ss;
	
	@PostMapping("/postvalue")
	public String post(@RequestBody StudentEntity a) throws NumberNotFoundException
	{
		return ss.post(a);
	}
	@GetMapping("/getvalue")
	public List<StudentEntity> getAll()
	{
		return ss.getAll();
	}
	@PutMapping("/putvalue/{a}")
	public String put(@RequestBody StudentEntity s,@PathVariable Integer a)
	{
		return ss.put(s,a);
	}
	@DeleteMapping("/getdelete")
	public String getdel(@RequestParam Integer a)
	{
		return ss.getdel(a);
	}
	@PatchMapping("/putroll/{a}")
	public String putRoll(@RequestBody StudentEntity s,@PathVariable Integer a)
	{
		return ss.putRoll(s,a);
	}
	@GetMapping("/getname/{a}")
	public String getName(@PathVariable Integer a)
	{
		return ss.getName(a);
	}

}
