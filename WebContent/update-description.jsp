<%@page import="java.util.Map.Entry"%>
<%@page import="java.util.Map"%>
<%@page import="java.util.HashMap"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@page import="tralistman.config.CkEditor"%>
<%@page import="tralistman.model.CkEditorData"%>
<%@taglib uri="http://ckeditor.com" prefix="ckeditor"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://ckeditor.com" prefix="ckeditor"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<script src="includes/js/jquery-1.11.1.js" type="text/javascript"></script> 
<script src="includes/js/upd-description.js" charset="utf-8"></script>
<title>Insert title here</title>

</head>
<body>
THIS IS UPDATE DESCRIPTION
     <%
        CkEditorData ckEditor = new CkEditorData();
      %>
    <br>
    <br>    
<form method="post" name="frm-updDescription" action = "updateDescriptionServlet">
    <label>Brands: </label>
    <select name = "cboBrands"  id ="cboBrands" autofocus>
        <option value="0">SELECT</option>
    </select>
    <br>
    <br>
    <label>Product Type: </label>
    <select  name = "cboProductTypes" id="cboProductTypes" disabled>
        <option value="0">SELECT</option>
    </select>
    <br>
    <br>
    <label>Language: </label>
    <select name ="cboLanguages" id ="cboLanguages" disabled>
        <option value="0">SELECT</option>
    </select>
    <br><br>
    <label>Subtitle: </label>
    <br>
    <input style="height: 50px; width: 700px;" id="txtSubtitle" name="txtSubtitle">
    <br><br>
    <label>Description: </label>
    <br>
    <textarea name="txtDescription" id="txtDescription"></textarea>
    <ckeditor:replace replace="txtDescription" basePath="CKEditor/" config="<%=ckEditor.getCkDescription()%>"></ckeditor:replace>
    <br><br>
    <label>Features: </label>
    <br>
    <textarea style="height: 70px; width: 700px;" name ="txtFeatures" id ="txtFeatures"></textarea>
    <br><br>
    <label>Supplied: </label>
    <br>
    <textarea name="txtSupplied" id="txtSupplied"></textarea>
    <ckeditor:replace replace="txtSupplied" basePath="CKEditor/" config="<%=ckEditor.getCkSupplied()%>" ></ckeditor:replace>
    <br><br>
    <label>Save: </label>
    <br>
    <input style="height: 50px; width: 700px;" name="txtSave" id="txtSave">
    <br><br>
    <button type="submit" id = "btnEditDescription">UPDATE DESCRIPTION</button>
</form>

<form method="post" action="logoutServlet">
    <button type="submit" id = "btn">LOGOUT</button>

</form>


</body>
</html>