<%@page import="java.sql.Connection"%>
<%@page import="java.sql.ResultSet"%>
<%@page import="java.sql.PreparedStatement"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.List"%>
<%@page import="org.apache.jasper.tagplugins.jstl.core.ForEach"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<%@page import="classes.Description"%>
<%@page import="connection.DbManager"%>
<%@page import="connection.User"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%-- <jsp:include page="Main.jsp" /> --%>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>ADD DESCRIPTION</title>
</head>
<body>
<br><br>

<form method = "post" action = "Description">
<label>Brands: </label>
<select name = "cboBrands" onChange="JSGetSelectedItem()">
<option value="-">-</option>
	<%	
	
	PreparedStatement query = null;
	ResultSet rs = null;
	String Brands = null;
	Connection conn;
	int brandID;
	List<String> brandlist = new ArrayList<String>();
	conn = DbManager.repreaderCFXb2b();
	try{
		query = conn.prepareStatement
				("SELECT `BrandID`,CONCAT(`BrandID`,' - ', NAME)AS BrandName FROM brands");
		
		System.out.println(query);
		rs = query.executeQuery();
		//status = rs.next();
			while (rs.next())
			{
				Brands = rs.getString("BrandName");	
				brandID = rs.getInt("BrandID");	
				out.println(Brands);
				%>
				<option value="<%=brandID%>"><%=Brands%></option>
				<%
				brandlist.add(Brands);
				
			}
	} 
	catch (Exception e) 
	{
		System.out.println(e);
	}		
	
	finally
	{			
		DbManager.closeDB(conn, query, rs);
	}	
 %>
</select>

<br>
<br>
<label>Product Type: </label>
<select name = "cboProducts">
<option value="-">-</option>
	<%	
	PreparedStatement query1 = null;
	ResultSet rs1 = null;
	String Brands1 = null;
	Connection conn1;
	int ProductColorID;
	String Description;
	List<String> ProductList = new ArrayList<String>();
	conn1 = DbManager.repreaderCFXb2b();
	try{
		query1 = conn1.prepareStatement
				("SELECT ProductColorID, Description FROM `uv_product_colors`");
		
		System.out.println(query);
		rs1 = query1.executeQuery();
		//status = rs.next();
			while (rs1.next())
			{
				Description = rs1.getString("Description");	
				ProductColorID = rs1.getInt("ProductColorID");	
				out.println(Brands);
				%>
				<option value="<%=ProductColorID%>"><%=Description%></option>
				<%
				ProductList.add(Description);
				
			}
	} 
	catch (Exception e) 
	{
		System.out.println(e);
	}		
	
	finally
	{			
		DbManager.closeDB(conn1, query1, rs1);
	}	
 %>
</select>


<br>
<br>
<label>Language: </label>
<select name = "cboLanguages">
<option value="-">-</option>
	<%	
	PreparedStatement query2 = null;
	ResultSet rs2 = null;
	String Brands2 = null;
	Connection conn2;
	int LanguageID;
	String Language;
	List<String> LanguageList = new ArrayList<String>();
	conn2 = DbManager.repreaderCFXb2b();
	try{
		query2 = conn2.prepareStatement
				("SELECT `LanguageID`,NAME FROM languages");
		
		System.out.println(query);
		rs2 = query2.executeQuery();
		//status = rs.next();
			while (rs2.next())
			{
				Language = rs2.getString("NAME");	
				LanguageID = rs2.getInt("LanguageID");	
				out.println(Brands);
				%>
				<option value="<%=LanguageID%>"><%=Language%></option>
				<%
				LanguageList.add(Language);
				
			}
	} 
	catch (Exception e) 
	{
		System.out.println(e);
	}		
	
	finally
	{			
		DbManager.closeDB(conn2, query2, rs2);
	}	
 %>
</select>

<br>
<br>
<br>

<label>Description: </label><br>
<textarea rows="15" cols="100" name = "txtDescription">
</textarea>
<br>
<br>
<label>Features: </label><br>
<textarea rows="10" cols="100" name = "txtFeatures">
</textarea>
<br>
<br>
<label>Supplied: </label><br>
<textarea rows="10" cols="100" name = "txtSupplied">
</textarea>
<br>
<br>
<label>Save: </label><br>
<textarea rows="3" cols="100" name = "txtSave">
</textarea>
<br>
<br>
<button type = "submit">ADD DESCRIPTION</button>
</form>


</body>
</html>