<%@page import="jakarta.servlet.http.HttpSession"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>About Us Page</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<style>
    body {
        font-family: 'Poppins', sans-serif;
        background-color: #f8f9fa;
    }

    .about-section {
        background-color: #ffffff;
        box-shadow: 0px 6px 18px rgba(0, 0, 0, 0.1);
        transition: 0.3s ease-in-out;
    }

    .about-section:hover {
        transform: scale(1.02);
        box-shadow: 0px 8px 24px rgba(0, 0, 0, 0.15);
    }

    .about-desc {
        max-width: 700px;
        font-size: 16px;
        color: #555;
        line-height: 1.6;
    }

    .notes-list .list-group-item {
        background-color: transparent;
        border: none;
        font-size: 15px;
        color: #333;
        padding: 10px 0;
        text-align: left;
    }

    .notes-list .fa-check {
        font-size: 14px;
    }
</style>
	
<body>
	<%
		String username1 = (String)session.getAttribute("username");
		if(username1 == null){
			response.sendRedirect("login.jsp");
		}
		
	%>
	<%@include file="headers.jsp" %>
<div class="container about-section shadow-lg p-4 mt-5 rounded-3">
    <!-- Heading -->
    <h2 class="text-center fw-bold text-primary mb-3">
        About <span class="text-warning">E-Notes</span>
    </h2>
    <hr class="w-25 mx-auto mb-4" style="height: 3px; background-color: #0d6efd; border: none;">

    <!-- Description -->
    <p class="about-desc text-center mx-auto">
        We provide the best experience for users to add, manage, and access custom notes 
        with excellent quality and a clean, user-friendly interface.
    </p>

    <!-- Notes Section -->
    <div class="notes-list mt-4">
        <h5 class="fw-semibold mb-3 text-dark text-center">Key Features:</h5>
        <ul class="list-group list-group-flush w-50 mx-auto">
            <li class="list-group-item">
                <i class="fa-solid fa-check text-success me-2"></i> Create and manage custom notes
            </li>
            <li class="list-group-item">
                <i class="fa-solid fa-check text-success me-2"></i> Easy-to-use interface for better experience
            </li>
            <li class="list-group-item">
                <i class="fa-solid fa-check text-success me-2"></i> High-quality storage and retrieval system
            </li>
            <li class="list-group-item">
                <i class="fa-solid fa-check text-success me-2"></i> Access your notes from anywhere, anytime
            </li>
        </ul>
    </div>
</div>

</body>
</html>