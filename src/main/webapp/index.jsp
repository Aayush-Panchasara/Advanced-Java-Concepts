<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Welcome</title>
<link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
	<main>
	<%@ include file="header.jsp" %>
	<div class="home-div">
	<form action="add-employee.jsp" method="get">
		<button class="add-new-emp-btn" type="submit">Add New
			Employee</button>
	</form>
	<jsp:include page="show-all-employee.jsp"></jsp:include>
	</div>
	<%@ include file="footer.jsp" %>
	</main>
</body>
</html>