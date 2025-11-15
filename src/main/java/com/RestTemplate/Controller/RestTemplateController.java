package com.RestTemplate.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Result.Entity.ResultEntity;
import com.Result.Service.ResultService;

@RestController
public class RestTemplateController {
	
	@Autowired
	ResultService rs;
	
	@PostMapping("/getresult")
	public List<ResultEntity> getResult()
	{
		return rs.getResult();
	}
	@GetMapping("/getall")
	public List<ResultEntity> getAll()
	{
		return rs.getAll();
	}
	@GetMapping("/gettop")
	public List<ResultEntity> getTop()
	{
		return rs.getTop();
	}
	@GetMapping("/gettop3")
	public List<ResultEntity> getThree()
	{
		return rs.getThree();
	}
//	@GetMapping

}
