<%@page import="jakarta.servlet.http.HttpSession"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%
		HttpSession session2 = request.getSession(false);
		if(session2 != null && session2.getAttribute("user") != null){
			String user = (String)session2.getAttribute("user");
	%>
			<h2>Welcome: <%=user %>!</h2>
			<a href="addItemToCartServlet"> Add To Cart</a>
			<a href="logoutServlet">logout</a>
	<%
		}else{
			response.sendRedirect("login.jsp");
		}
	%>
</body>
</html>