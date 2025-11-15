package com.MarkSheet.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.MarrkSheet.Entity.MarkSheetEntity;

public interface MarkSheetRepository extends JpaRepository<MarkSheetEntity,Integer>{
//	public String post(List<MarkSheetEntity> a);
	
	@Query(value="SELECT name FROM marksheetdb.mark_sheet WHERE name=?1",nativeQuery=true)
	public String getRoll(Integer a);

}
