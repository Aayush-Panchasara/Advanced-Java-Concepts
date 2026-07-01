package com.employee.utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	public static Connection createConncetion() {
		String mysqlUrl = "jdbc:mysql://localhost:3306/employee_db";
		String userName = "root";
		String password = "root";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			return DriverManager.getConnection(mysqlUrl,userName, password);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}
