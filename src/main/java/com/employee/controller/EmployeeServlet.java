package com.employee.controller;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.employee.dao.EmployeeDAO;
import com.employee.model.Employee;

/**
 * Servlet implementation class EmployeeServlet
 */
@WebServlet("/register")
public class EmployeeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public EmployeeServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String firstName = request.getParameter("firstName");
		String lastName = request.getParameter("lastName");
		String userName = request.getParameter("userName");
		String password = request.getParameter("password");
		String address = request.getParameter("address");
		String contactNumber = request.getParameter("contactNumber");
		Map<String, String> errors = new HashMap<>();
		if (firstName == null || firstName.trim().isEmpty()) {
		    errors.put("firstName", "First Name is required");
		}
		if (lastName == null || lastName.trim().isEmpty()) {
			errors.put("lastName", "Last Name is required");
		}
		if (userName == null || userName.trim().isEmpty()) {
			errors.put("userName", "User Name is required");
		}
		if (password == null || password.trim().isEmpty()) {
			errors.put("password", "Password is required");
		}
		if(password.length() < 8){
			errors.put("password", "Password must be at least 8 characters.");
		}
		if (address == null || address.trim().isEmpty()) {
			errors.put("address", "Address is required");
		}
		if (contactNumber == null || contactNumber.trim().isEmpty()) {
			errors.put("contactNumber", "Contact Number is required");
		}
		if(!contactNumber.matches("\\d{10}")){
			errors.put("contactNumber","Contact Number must contain exactly 10 digits.");
		}
		if(!errors.isEmpty()){
			request.setAttribute("errors", errors);
			request.setAttribute("employee", new Employee(firstName, lastName, userName, password, address, contactNumber));
			request.getRequestDispatcher("add-employee.jsp").forward(request,response);
		    return;
		}
		
		Employee employee = new Employee(firstName, lastName, userName, password, address, contactNumber);
		EmployeeDAO emp = new EmployeeDAO();
		emp.insert(employee);
		request.setAttribute("userName", employee.getUserName());
		response.sendRedirect("home");
	}
}
