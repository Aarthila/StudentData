package com.MarkSheet.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.MarkSheet.Repository.MarkSheetRepository;
import com.MarrkSheet.Entity.MarkSheetEntity;

@Repository
public class MarkSheetDao {
	@Autowired
	MarkSheetRepository mr;
	
	public String post(List<MarkSheetEntity> a)
	{
		mr.saveAll(a);
		return "Saved Successfully";
	}
	public List<MarkSheetEntity> getAll()
	{
		return mr.findAll();
	}
	public String getRoll(Integer a)
	{
		return mr.getRoll(a);
	}
//	public String putMark(MarkSheetEntity m,Integer a)
//	{
//		MarkSheetEntity mark=mr.findById(a).get();
//		mark.
//	}

}
