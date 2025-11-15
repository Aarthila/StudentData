package com.Result.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.RestTemplate.Controller.PojoStudentDetails;
import com.RestTemplate.Controller.PojoStudentMarkSheet;
import com.Result.Dao.ResultDao;
import com.Result.Entity.ResultEntity;

@Service
public class ResultService {
	@Autowired
	ResultDao rd;
	@Autowired
	RestTemplate rt;

	public List<ResultEntity> getResult() {
		
		String url="http://localhost:8090/stu/api/getvalue";
		ResponseEntity<List<PojoStudentDetails>> details=rt.exchange(url,HttpMethod.GET,null,new ParameterizedTypeReference<List<PojoStudentDetails>>() {});
		List<PojoStudentDetails> bio=details.getBody();
		String url1="http://localhost:8091/mark/api/getvalue";
		ResponseEntity<List<PojoStudentMarkSheet>> check=rt.exchange(url1, HttpMethod.GET,null,new ParameterizedTypeReference<List<PojoStudentMarkSheet>>() {});
		List<PojoStudentMarkSheet> mark=check.getBody();
		
		
		ArrayList<ResultEntity> results=new ArrayList<>();
		
		bio.forEach(x-> {
			ResultEntity result=new ResultEntity();
			
			mark.forEach(y-> {
				if(x.getRollNumber()==y.getRollNumber())
				{
					result.setName(x.getName());
					result.setRollNumber(x.getRollNumber());
					result.setTotalMarks((y.getSem1Total()+y.getSem2Total())/2);
					
					if(x.getAttendance()>90 && result.getPercentage()<=95) result.setTotalMarks(result.getTotalMarks()+5);
					else if(x.getAttendance()>90 && result.getPercentage()<=96) result.setTotalMarks(result.getTotalMarks()+4);
					else if(x.getAttendance()>90 && result.getPercentage()<=97) result.setTotalMarks(result.getTotalMarks()+3);
					else if(x.getAttendance()>90 && result.getPercentage()<=98) result.setTotalMarks(result.getTotalMarks()+2);
					else if(x.getAttendance()>90 && result.getPercentage()<=99) result.setTotalMarks(result.getTotalMarks()+1);
					
					result.setPercentage(result.getTotalMarks());
				}
			});
			
					results.add(result);
			});
		
			return rd.getResult(results);
	}
	
	public List<ResultEntity> getAll()
	{
		return rd.getAll();
		
	}
	public List<ResultEntity> getTop() 
	{
		List<ResultEntity> top=rd.getAll();
		return top.stream().sorted(Comparator.comparing(ResultEntity::getTotalMarks).reversed()).limit(1).collect(Collectors.toList());
	}
	public List<ResultEntity> getThree()
	{
		List<ResultEntity> toppers=rd.getAll();
		return toppers.stream().sorted(Comparator.comparing(ResultEntity::getTotalMarks).reversed()).limit(3).collect(Collectors.toList());
	}

}
