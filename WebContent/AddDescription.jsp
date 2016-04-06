<%@page import="java.util.ArrayList"%>
<%@page import="java.util.List"%>
<%@page import="org.apache.jasper.tagplugins.jstl.core.ForEach"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<%@page import="classes.Description"%>
<%@page import="connection.User"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<jsp:include page="Main.jsp" />
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<br><br>

<%
List<String> brands =  User.getBrands();%>


Brands: <select name = "BrandNames" style="width: 100px">
</select>
<c:forEach var="i" begin="1" end="5">
   Item <c:out value="${i}"/><p>
</c:forEach>

<%ArrayList<String> list = (ArrayList<String>) request.getAttribute("Description");
for(String category : list) {  out.println(category);
}
 %>
 <c:forTokens items="Zara,nuha,roshy" delims="," var="name">
   <c:out value="${name}"/><p>
</c:forTokens>

<textarea rows="10" cols="100">
At w3schools.com you will learn how to make a website. We offer free tutorials in all web development technologies. 
</textarea>

</body>
</html>