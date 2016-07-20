<%@page import="tralistman.model.loginModel"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@page import="tralistman.model.loginModel"%>
<%@include file="header.jsp"%>
<body>

<div class="container-fluid">
		<div id="side-bar">
			<div id="logo-container">
				<div id="logo"></div>
				<div id="logo-label">
					<span>Tralistman</span>
					<span id="logo-description">Centralized Listing Content Management</span>
				</div>
			</div>
			<div id="css-menu">
				<ul>
					<li class="menu-list">Brands</li>
					<li class="menu-list">Product Types</li>
					<li class="menu-list">Description Content</li>
				</ul>
			</div>
		</div>
		
		<div id="sub-menu">
			<div class="col-3">
				<input id="txt-brands" type="text" class="txt-filter" placeholder="              Select Brand">
				<span>
				<i id="brand-down" class="fa fa-chevron-circle-down fa-3" aria-hidden="true"></i>
				</span>
				
				<div id="container-brands">
					<ul id="filter-brand-list">
						
					</ul>
					<input type="hidden" id="hidden-brand" >
				</div>
			</div>
			<div class="col-3">
				<input id="txt-products" type="text" class="txt-filter" readonly placeholder="          Select Product Type">
				<span>
				<i  id="product-down" class="fa fa-chevron-circle-down fa-3" aria-hidden="true" ></i>
				</span>
				
				<div id="container-products">
					<ul id="filter-product-list">
						
					</ul>
					<input type="hidden" id="hidden-product" >
				</div>
			</div>
			<div class="col-3">
				<input id="txt-languages" type="text" class="txt-filter" readonly placeholder="           Select Language">
				<span>
				<i id="language-down" class="fa fa-chevron-circle-down fa-3" aria-hidden="true"></i>
				</span>
				
				<div id="container-languages">
					<ul id="filter-language-list">
						
					</ul>
				</div>
			</div>
			<div class="col-3 sub-icon">
				<span id="clau" class="fa-stack fa-lg fa-p" aria-hidden="true">
				  <i class="fa fa-circle fa-stack-2x"></i>
				  <i class="fa fa-plus fa-stack-1x fa-inverse"></i>
				</span>
				<span class="fa-stack fa-lg fa-h" aria-hidden="true">
				  <i class="fa fa-circle fa-stack-2x"></i>
				  <i class="fa fa-home fa-stack-1x fa-inverse"></i>
				</span>
				<span class="fa-stack fa-lg fa-u" aria-hidden="true">
				  <i class="fa fa-circle fa-stack-2x"></i>
				  <i class="fa fa-user fa-stack-1x fa-inverse"></i>
				</span>
			</div>
		</div>
		
		<div id="display-record">
			<!--<div id="desciption-id">
				<div class="descripiton-info">
					
					<div class="description-product">
						<span class="product-type-label"></span>
					</div>
					<div class="description-brands-language">
						<div class="description-brands"></div>
						<div class="description-languages"></div>
					</div>
					<div class="display-subtitle"></div>
				</div>
				<div class="descripiton-details">
					<div class="description-content"></div>
					<div class="description-other">
						<div class="description-features"></div>
						<div class="description-supplied"></div>
						<div class="description-save"></div>
						<div class="description-edit"></div>
					</div>
				</div>
			</div> -->
		</div>
	
	</div>

<!--  MODAL FOR UPDATE -->
<div id="update-description" style="display: none; background-color:#cdcdcd;">
	test
</div>

<!-- <table id = "tbl-description">
<tr>
<th>ID</th>
<th>Brand</th>
<th>Product</th>
<th>Language</th>
<th>Description</th>
</tr>
</table>
 -->


<label id ="description"></label>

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