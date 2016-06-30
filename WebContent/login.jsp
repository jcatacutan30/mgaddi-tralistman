<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<link type="text/css" rel="stylesheet" href="includes/css/login.css">
<link type="text/css" rel="stylesheet" href="includes/plugins/font-awesome/css/font-awesome.css">
<script src="includes/plugins/jquery/jquery-2.1.4.min.js"></script>
<title>Insert title here</title>
</head>
<body>

		<div class="container">
		<div id="login">
		<div id="con">
			<div id="loginPage">
				<form method="post" action="loginServlet" class="form-inline">
					<h3 style="text-align: center;"> Tralistman </h3>
					<span class="input-icon">
						<input type="text" id="txt-username" name="txt-username"  required="required"  placeholder=" Username">
						<i class="fa fa-user login-icons"></i>
					</span>
					<span class="input-icon">
						<input type="password" id="txt-password" name="txt-password" required="required"  placeholder=" Password">
						<i class="fa fa-lock login-icons"></i>
					</span>
					
					<span id="login-error"></span> 
					<button type="submit" id="button-login"	name="loginout"><i class="fa fa-sign-in"></i> Login</button>
				</form>
			</div>
			
			<div id="column2">
				<img id="tralistman-logo" src="includes/images/logo-large.png" height="70%" width="90%" >
				<label>Centralized Listing Content Management</label>
			</div>
		</div>
			
		</div>
	</div>
	
	
</body>	
</html>