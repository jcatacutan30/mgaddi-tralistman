<%@page import="java.util.Map.Entry"%>
<%@page import="java.util.Map"%>
<%@page import="java.util.HashMap"%>
<%@page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@page import="tralistman.config.CkEditor"%>
<%@page import="tralistman.model.CkEditorData"%>
<%@page import="tralistman.model.descriptionModel"%>
<%@taglib uri="http://ckeditor.com" prefix="ckeditor"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://ckeditor.com" prefix="ckeditor"%>
<html>
<head>
<meta charset='utf-8'>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<script src="https://ajax.googleapis.com/ajax/libs/jquery/1.12.2/jquery.min.js" type="text/javascript" charset="utf-8"></script>
<script src="includes/js/add-description.js" charset="utf-8"></script>
<title>Insert title here</title>
</head>
<body>

THIS IS ADD DESCRIPTION

    <% 
        CkEditorData ckEditor = new CkEditorData();
    	descriptionModel data = (descriptionModel) session.getAttribute("data");
        Map<Integer, String> mapBrands = new HashMap<Integer, String>();
        Map<Integer, String> mapProductTypes = new HashMap<Integer, String>();
        Map<Integer, String> mapLanguages = new HashMap<Integer, String>();
        mapBrands = data.getBrands();
        mapProductTypes = data.getProductType();
        mapLanguages = data.getLanguage();
    %>
    <form method="post" name="frmAddDescription"  onSubmit="return DescriptionValidation()" action="createDescriptionServlet">

    <label>Brands: </label>
    <select name ="cboBrands" id ="cboBrands" autofocus>
        <option value="0">SELECT</option>
        <%
            for (Entry<Integer, String> brand : mapBrands.entrySet()) 
            {
        %>
        <option value="<%=brand.getKey()%>"><%=brand.getValue()%></option>
        <%
            }
        %>
    </select>
    <br>
    <br>
    <label>Product Type: </label>
    <select name="cboProductTypes" id="cboProductTypes">
        <option value="0">SELECT</option>
        <%
            for (Entry<Integer, String> prodType : mapProductTypes.entrySet()) 
            {
        %>
        <option value="<%=prodType.getKey()%>"><%=prodType.getValue()%></option>
        <%
            }
        %>
    </select>
    <br>
    <br>
    <label>Language: </label>
    <select name ="cboLanguages" id ="cboLanguages">
        <option value="0">SELECT</option>
        <%
            for (Entry<Integer, String> language : mapLanguages.entrySet()) 
            {
        %>
        <option value="<%=language.getKey()%>"><%=language.getValue()%></option>
        <%
            }
        %>
    </select>
    <br>
    <br>

    <label>Subtitle: </label>
    <br>
    <textarea style="height: 50px; width: 700px;" id="txtSubtitle" name="txtSubtitle" ></textarea>

    <br>
    <br>

    <label>Description: </label>
    <br>
    <textarea name="txtDescription" id="txtDescription"></textarea>
    <ckeditor:replace replace="txtDescription" basePath="CKEditor/"
        config="<%=ckEditor.getCkDescription()%>"></ckeditor:replace>
    <br>
    <br>

    <label>Features: </label>
    <br>
    <textarea style="height: 70px; width: 700px;" name ="txtFeatures" id ="txtFeatures"></textarea>
    <br>
    <br>

    <label>Supplied: </label>
    <br>
    <textarea name="txtSupplied" id="txtSupplied"></textarea>
    <ckeditor:replace replace="txtSupplied" basePath="CKEditor/"
        config="<%=ckEditor.getCkSupplied()%>" ></ckeditor:replace>
    <br>
    <br>

    <label>Save: </label>
    <br>
    <input style="height: 50px; width: 700px;" name="txtSave" id="txtSave">
    <br>
    <br>

    <button type="submit" id = "btnAddDescription">ADD DESCRIPTION</button>
</form>
</body>
</html>