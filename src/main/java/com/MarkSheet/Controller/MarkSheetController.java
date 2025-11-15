package com.MarkSheet.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.MarkSheet.Service.MarkSheetService;
import com.MarrkSheet.Entity.MarkSheetEntity;

@RestController
@RequestMapping("/mark/api")
public class MarkSheetController {
	@Autowired
	MarkSheetService ms;
	
	@PostMapping("/postmark")
	public String post(@RequestBody List<MarkSheetEntity> a)
	{
		return ms.post(a);
	}
	@GetMapping("/getvalue")
	public List<MarkSheetEntity> getAll()
	{
		return ms.getAll();
	}
	@GetMapping("/getroll/{a}")
	public String getRoll(@PathVariable Integer a)
	{
		return ms.getRoll(a);
	}
//	@PutMapping("/putvalues")
//	public String putMark(MarkSheetEntity m,Integer a)
//	{
//		return ms.putMark(m,a);
//	}
	

}
