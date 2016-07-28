<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">

<script src="includes/js/jquery-1.11.1.js" type="text/javascript"></script> 
<script src="includes/js-codes/add-brand.js" charset="utf-8"></script>
<link href="includes/css-codes/add-brand.css" rel="stylesheet" type="text/css">


</head>
<body>
	<form method = "post" id="frm-brand" onSubmit="return BrandValidation()" action = "addBrandServlet">
	<br>
		<label>Brand name:</label> 
		<input style="height: 30px; width: 300px;"	name="txt-brand_name" id="txt-brand_name"><br>
		<br>
		<label>Brand label:</label>
		<input style="height: 30px; width: 300px;" name="txt-brand_label" id="txt-brand_label">
		<div id = "status-brand_label"> </div><br>
		<br>
		<label>Template Directory:</label> 
		<input style="height: 30px; width: 300px;" name="txt-brand_directory" id="txt-brand_directory"><br>
		<br>
		<label>BrandFPID:</label> 
		<input style="height: 30px; width: 300px;" name="txt-brand_FPID" id="txt-brand_FPID" onkeypress="return checkValue(event)"><label id = "status-brand_FPID"> </label><br>
		<br>
		<input type="checkbox" id="cbo-packaging" name = "cbo-packaging">Packaging
		<input type="checkbox" id="cbo-max_packaging" name="cbo-max_packaging">Maximum size of packaging
		
	
		<br>
		<br>
		<button type="submit" id = "btn-brand-add">ADD BRAND</button>
		
			
		
	</form>


</body>
</html>