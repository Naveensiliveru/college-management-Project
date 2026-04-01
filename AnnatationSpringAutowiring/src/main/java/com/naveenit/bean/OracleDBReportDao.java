package com.naveenit.bean;

import org.springframework.stereotype.Repository;

@Repository("dao")
public class OracleDBReportDao implements ReportDao  {

	@Override
	public void getData() {
		System.out.println(" getting data from  oracle db");
		
	}

}
