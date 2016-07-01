<%@page import="tralistman.model.loginModel"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@page import="tralistman.model.loginModel"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<link type="text/css" rel="stylesheet" href="includes/css/main-menu.css">
<link type="text/css" rel="stylesheet" href="includes/plugins/font-awesome/css/font-awesome.css">
<script src="includes/plugins/jquery/jquery-2.1.4.min.js"></script>
<script src="includes/js/view-desription.js"></script>
<title>Insert title here</title>
</head>
<body>
<div id="container">
		<div id="main-menu">
			<div id="brand-logo">
				<div id="logo">
					<img src="includes/images/logo-without-bg.png" width="120" height="120">
				</div>
				<div id="logo-label">
					Tralist <span>Man</span>
				</div>
				<div id="logo-desc">Centralized Listing Content <span>Management</span></div>
			</div>
			
			<div id="cssmenu">
		        <ul>
					<li class="has-sub open">
						
							<span style="padding-left: 7px;">
								Brand
							</span>
							<div class="input-filter-container" style="padding-left: 6px;">
								<div><input type="text" id="txt-brand"></div>
								<div class="input-arrow"><i class="fa fa-arrow-circle-down"></i></div>
							</div>
							<div  id="brand-list"class="list-filter" style="color: #FFF;height: 114px;overflow-y: scroll;padding-right: 8px;padding-left:5px;width: 93%;font-size: 14px;color:#FFF" >
								<ul id="brand-ul" ></ul>
								<input type="text" id="hidden-brand" value="">
							</div>
		            </li>
		            
		            <li class="has-sub open">
						
							<span style="padding-left: 7px;">
								Product Type
							</span>
							<div class="input-filter-container" style="padding-left: 6px;">
								<div><input type="text" id="txt-product" disabled></div>
								<div class="input-arrow"><i class="fa fa-arrow-circle-down"></i></div>
							</div>
							<div  id="product-list"class="list-filter" style="color: #FFF;height: 114px;overflow-y: scroll;padding-right: 8px;padding-left:5px;width: 93%;font-size: 14px;color:#FFF" >
								<ul id="product-ul" ></ul>
								<input type="text" id="hidden-product" value="">
							</div>
		            </li>
		            <li class="has-sub open">
						
							<span style="padding-left: 7px;">
								Language
							</span>
							<div class="input-filter-container" style="padding-left: 6px;">
								<div><input type="text" id="txt-language" disabled></div>
								<div class="input-arrow"><i class="fa fa-arrow-circle-down"></i></div>
							</div>
							<div  id="language-list"class="list-filter" style="color: #FFF;height: 114px;overflow-y: scroll;padding-right: 8px;padding-left:5px;width: 93%;font-size: 14px;color:#FFF" >
								<ul id="language-ul" ></ul>
								<input type="text" id="hidden-language" value="">
							</div>
		            </li>
		            
		        </ul>
		
		    </div>
		</div>

		<div id="main-page-cont" class="batches-page" style="margin-left: 15%;">

		    <div>
		    	<div id="subtitle-part">
		    		<strong><label>Subtitle</label></strong>
		    		<span id="subtitle"></span>
		    	</div>
		    	<div id="description-part">
		    		<strong><label>Description</label></strong>
		    		<span id="description"></span>
		    	</div>
		    	<div id="other-part">
		    		<div id="feature-part">
		    			<strong><label>Feature</label></strong>
		    			<span id="feature"></span>
		    		</div>
		    		<div id="supplied-part">
		    			<strong><label>Supplied</label></strong>
		    		<span id="supplied"></span>
		    		</div>
		    		<div id="save-part">
		    			<strong><label>Save</label></strong>
		    			<span id="save"></span>
		    		</div>
		    	</div>
		    </div>
		    
		</div>




	<!--  <%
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

	/LOG-IN 

	<form method="post" action="descriptionServlet">
		<input type="submit" name="btn-addDescription" value="Add Description">
	</form>
	<form method="post" action="update-description.jsp">
		<button type="submit" name="btn-updDescription">Update
			Description</button>
	</form>

	<form method="post" action="Logout">
		<button type="submit" value="Logout" name="logout">Logout</button>
	</form>-->

</body>
</html>