package com.MarkSheet.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.MarkSheet.Dao.MarkSheetDao;
import com.MarrkSheet.Entity.MarkSheetEntity;

@Service
public class MarkSheetService {
	@Autowired
	MarkSheetDao md;
	
	public String post(List<MarkSheetEntity> a)
	{
		a.forEach(x->{
			
				x.setSem1Total(x.getSem1Theory()+x.getSem1Practicals());
				x.setSem2Total(x.getSem2Theory()+x.getSem2Practicals());
				});
		return md.post(a);
	}
	public List<MarkSheetEntity> getAll()
	{
		return md.getAll();
	}
	public String getRoll(Integer a)
	{
		return md.getRoll(a);
	}
//	public String putMark(MarkSheetEntity m,Integer a)
//	{
//		return md.putMark(m,a);
//	}

}
