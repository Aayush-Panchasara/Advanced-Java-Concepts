<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
	<main>
		<%@ include file="header.jsp"%>
		<div class="form-div">
			<div class="form-div-div">
				<h1>Employee Registration Form</h1>
				<form class="registration-form" action="register" method="post">
					<div>
						<label>First Name <span class="required">*</span></label> 
						<input type="text" name="firstName" placeholder="First Name" value="${employee.firstName }">
						<span> ${errors.firstName} </span>
					</div>
					<div>
						<label>Last Name <span class="required">*</span></label> 
						<input type="text" name="lastName" placeholder="Last Name" value="${employee.lastName }"> 
						<span> ${errors.lastName} </span>
					</div>
					<div>
						<label>User Name <span class="required">*</span></label> 
						<input type="text" name="userName" placeholder="User Name" value="${employee.userName }"> 
						<span> ${errors.userName} </span>
					</div>
					<div>
						<label>Password <span class="required">*</span></label> 
						<input type="password" name="password" placeholder="Password" value="${employee.password }"> 
						<span> ${errors.password} </span>
					</div>
					<div>
						<label>Address <span class="required">*</span></label> 
						<input type="text" name="address" placeholder="Address" value="${employee.address }"> 
						<span> ${errors.address} </span>
					</div>
					<div>
						<label>Contact Number <span class="required">*</span></label> 
						<input type="tel" name="contactNumber" placeholder="Contact Number" value="${employee.contactNumber }"> 
						<span> ${errors.contactNumber} </span>
					</div>
					<div class="form-btn-div">
						<button class="submit-btn" type="submit">Submit</button>
						<button class="back-btn" onclick="window.location.href='home'" type="button">Back</button>
					</div>
				</form>
			</div>
		</div>
		<%@ include file="footer.jsp"%>
	</main>
</body>
</html>