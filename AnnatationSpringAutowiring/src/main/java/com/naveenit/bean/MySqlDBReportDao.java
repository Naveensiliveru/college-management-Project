package com.naveenit.bean;

import org.springframework.stereotype.Repository;

@Repository
public class MySqlDBReportDao  implements ReportDao{

	@Override
	public void getData() {
		System.out.println("getting data from mysql database");
		
		
	}

}
