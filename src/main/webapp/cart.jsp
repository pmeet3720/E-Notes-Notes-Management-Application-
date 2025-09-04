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
		HttpSession session5 = request.getSession(false);
		if(session5 != null && session5.getAttribute("user") != null){
			String user = (String)session5.getAttribute("user");
			
	%>
			<h1>Hello <%= user %>, Welcome to Cart!</h1>
			<p>Below is the list of added items</p>
			<ul>
				<li>Item-1</li>
			</ul>
	<%
		}else{
			response.sendRedirect("login.jsp");
		}
	%>

</body>
</html>