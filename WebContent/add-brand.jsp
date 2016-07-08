<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<script src="includes/js/jquery-1.11.1.js" type="text/javascript"></script> 
<script src="includes/js/add-brand.js" charset="utf-8"></script>
<title>Add Brands</title>
</head>
<body>
	<form method = "post" id="frm-brand" onSubmit="return BrandValidation()" action = "addBrandServlet">
		<label>Name:</label> 
		<input style="height: 30px; width: 300px;"	name="txt-brand_name" id="txt-brand_name"><br>
		<br>
		<label>Label:</label>
		<input style="height: 30px; width: 300px;" name="txt-brand_label" id="txt-brand_label"><label id = "lbl-brand_label"> </label><br>
		<br>
		<label>Template Directory:</label> 
		<input style="height: 30px; width: 300px;" name="txt-brand_directory" id="txt-brand_directory"><br>
		<br>
		<label>BrandFPID:</label> 
		<input style="height: 30px; width: 300px;" name="txt-brand_FPID" id="txt-brand_FPID" onkeypress="return checkValue(event)"><br>
		<br>
		<label>Has packaging?:</label>
		<select
			style="height: 30px; width: 300px;" name="cbo-brand_packaging" id="cbo-brand_packaging" autofocus>
			<option value="0">SELECT</option>
			<option value="TRUE">YES</option>
			<option value="FALSE">NO</option>
		</select><br>
		<br>
		<button type="submit" id = "btn-brand-add">ADD BRAND</button>
		
			
		
	</form>


</body>
</html>