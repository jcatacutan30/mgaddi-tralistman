<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<html>
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
    <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
    <!-- The above 3 meta tags *must* come first in the head; any other head content must come *after* these tags -->

    <meta name="description" content="Centralized Content Listing Management">
    <meta name="author" content="Edwin Abuan && Ma. Edralyn Rose Gaddi">

    <!--<link href="../includes/css/normalize.css" rel="stylesheet">-->
    <link href="includes/css/bootstrap.min.css" rel="stylesheet">
    <link href="includes/css/bootstrap-theme.css" rel="stylesheet">
    <link href="includes/css/elegant-icons-style.css" rel="stylesheet" />
    <!-- Custom styles -->
    <link href="includes/css/style.css" rel="stylesheet">
    <link href="includes/css/style-responsive.css" rel="stylesheet" />
    <!-- HTML5 shim and Respond.js IE8 support of HTML5 -->
    <!--[if lt IE 9]>
        <script src="../includes/js/html5shiv.js"></script>
        <script src="../includes/js/respond.min.js"></script>
    <![endif]-->
    <title>Tralistman</title>
<title>Insert title here</title>
</head>
<body  class="login-img3-body">

		<div class="container">
		<div id="login">
		<div id="con">
			<div id="loginPage">
				<form method="post" action="loginServlet"  class="login-form">
				
					<div class="login-wrap">
		                <h1 class="login-logo-text">Tralistman</h1>
		                <p>Centralized Content Listing Management</p>
		                <div class="input-group">
		                    <span class="input-group-addon"><i class="icon_profile"></i></span>
		                    <input type="text" class="form-control" id="txt-username" name="txt-username"  required="required"  placeholder=" Username" autofocus>
		                </div>
		                <div class="input-group">
		                    <span class="input-group-addon"><i class="icon_key_alt"></i></span>
		                    <input type="password" class="form-control" id="txt-password" name="txt-password" required="required"  placeholder=" Password">
		                </div>
		                <button type="submit" id="button-login"	name="loginout" class="btn btn-primary btn-lg btn-block btn-primary-style"><i class="fa fa-sign-in"></i> Login</button>
		            </div>
					
				</form>
			</div>
			
			
		</div>
			
		</div>
	</div>
	
	
</body>	
</html>