<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
	<table border="1" cellpadding="8" cellspacing="0">
		<thead>
			<tr>
				<th>First Name</th>
				<th>Last Name</th>
				<th>User Name</th>
				<th>Password</th>
				<th>Address</th>
				<th>Contact Number</th>
			</tr>
		</thead>
		<tbody>
			<c:forEach items="${employees}" var="emp">
        		<tr>
        			<td>${emp.firstName }</td>
        			<td>${emp.lastName }</td>
        			<td>${emp.userName }</td>
        			<td>${emp.password }</td>
        			<td>${emp.address }</td>
        			<td>${emp.contactNumber }</td>
        		</tr>
    		</c:forEach>
		</tbody>	
	</table>
</body>
</html>