<%@page import="java.util.List"%>
<%@page import="org.apache.jasper.tagplugins.jstl.core.ForEach"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<%@page import="connection.User"%>
<jsp:include page="Main.jsp" />
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<br><br>

<%
List<String> brandlist = User.getBrands();
%>

Brands: <select name = "BrandNames">
 <c:forEach var="User" items="${U}">
                                <option>${item}</option>
                            </c:forEach>
  <option value="volvo">Volvo</option>
  <option value="saab">Saab</option>
  <option value="mercedes">Mercedes</option>
  <option value="audi">Audi</option>
</select>

<textarea rows="10" cols="100">
At w3schools.com you will learn how to make a website. We offer free tutorials in all web development technologies. 
</textarea>

</body>
</html>