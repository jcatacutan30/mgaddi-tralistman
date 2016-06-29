<%@page import="tralistman.model.loginModel"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@page import="tralistman.model.loginModel"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<%
		loginModel model = (loginModel) session.getAttribute("data");
		String username = model.getUsername();
		String password = model.getPassword();
		String usertype = model.getUsertype();
		int userid = model.getUserid();
	%>

	Login successful!!!
	<br> User name :
	<label><%=username%></label>
	<br> Password :
	<label><%=password%> </label>
	<br> User Type :
	<label><%=usertype%> </label>
	<br> UserID :
	<label><%=userid%> </label>
	<br>
	<br>

	<!-- /LOG-IN -->

	<form method="post" action="descriptionServlet">
		<input type="submit" name="btn-addDescription" value="Add Description">
	</form>
	<form method="post" action="update-description.jsp">
		<button type="submit" name="btn-updDescription">Update
			Description</button>
	</form>

	<form method="post" action="Logout">
		<button type="submit" value="Logout" name="logout">Logout</button>
	</form>

</body>
</html>