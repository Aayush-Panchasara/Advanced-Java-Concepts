package com.employee.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.employee.model.Employee;
import com.employee.utils.DBConnection;

public class EmployeeDAO {
	public void insert(Employee emp) {
		String sql = "insert into employee(first_name,last_name,user_name,password,address,contact_number) values (?,?,?,?,?,?)";
		Connection con = DBConnection.createConncetion();
		try {
			PreparedStatement smst = con.prepareStatement(sql);
			smst.setString(1, emp.getFirstName());
			smst.setString(2, emp.getLastName());
			smst.setString(3, emp.getUserName());
			smst.setString(4, emp.getPassword());
			smst.setString(5, emp.getAddress());
			smst.setString(6, emp.getContactNumber());
			int result = smst.executeUpdate();
			if (result > 0) {
				System.out.println("Employee added Successfully!");
			} else {
				System.out.println("Insert operation failed!");
			}
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public List<Employee> select() {
		String sql = "select * from employee";
		List<Employee> employees = new ArrayList<>();
		Connection con = DBConnection.createConncetion();
		try {
			PreparedStatement smst = con.prepareStatement(sql);
			ResultSet result =  smst.executeQuery();
			while(result.next()) {
				employees.add(new Employee(result.getString(2), result.getString(3), result.getString(4), result.getString(5), result.getString(6), result.getString(7)));
			}
			return employees;
		} catch (Exception e) {
			System.out.println(e);
		}
		return null;
	}
}
