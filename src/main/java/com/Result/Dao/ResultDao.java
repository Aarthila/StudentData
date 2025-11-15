package com.Result.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Result.Entity.ResultEntity;
import com.Result.Repository.ResultRepository;

@Repository
public class ResultDao {
	@Autowired
	ResultRepository rr;

	public List<ResultEntity> getResult(List<ResultEntity> r) {
		return rr.saveAll(r);
		
	}
	
	public List<ResultEntity> getAll()
	{
		return rr.findAll();
	}

}
