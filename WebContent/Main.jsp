<%@page import="com.sun.xml.internal.txw2.Document"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

	<!-- LOG-IN -->
	Login successful!!!<br>	
		Username :
		<label><%= session.getAttribute("Username") %></label><br>
		User Type : 
		<label><%= session.getAttribute("UserType") %></label>
	<br><br>
	
	
	<a href="AddDescription.jsp" class="underline"><button type="button">Add Description</button>	</a>
	
</body>
</html>