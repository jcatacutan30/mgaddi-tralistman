<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

		<div id="loginPage">
		<form method="post" action="loginServlet" class="form-inline">
			<label>User name: </label><br>
			<input type="text" name="txt-username" class="form-control" required="required"	placeholder="Username" value="m.gaddi"><br>
			
			<label>Password:</label><br>
			<input type="password" name="txt-password" class="form-control"	required="required" placeholder="Password" value="P@ssw0rd1"><br><br>
			
			<button type="submit" class="btn btn-primary" value="login"	name="loginout">Log-in
			<span class="glyphicon glyphicon-log-in"></span>			
			</button>			
		</form>
	</div>
	
	
</body>	
</html>