<%@page import="com.royal.bean.UserBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Register</title>
    <!-- Bootstrap 5 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Font Awesome Icons -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">

    <style>
        body {
            font-family: 'Poppins', sans-serif;
            background-color: #f0f2f5;
            height: 100vh;
            margin: 0;
        }

        .register-card {
            width: 450px;
            background-color: #fff;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 6px 18px rgba(0, 0, 0, 0.15);
            margin:5% 37%;
        }

        .register-header {
            text-align: center;
            margin-bottom: 20px;
        }

        .register-header i {
            font-size: 50px;
            color: #0d6efd;
        }

        .form-control {
            padding-left: 40px;
            height: 45px;
        }

        .input-icon {
            position: absolute;
            top: 10px;
            left: 12px;
            color: #6c757d;
        }

        .form-group {
            position: relative;
            margin-bottom: 18px;
        }

        .btn-register {
            width: 100%;
            height: 45px;
            font-weight: bold;
            background-color: #0d6efd;
            color: #fff;
            border-radius: 50%;
            transition: all 0.3s;
        }

        .btn-register:hover {
            background-color: #0b5ed7;
        }

        .login-link {
            display: block;
            text-align: center;
            margin-top: 15px;
            font-size: 14px;
        }
        
    </style>
</head>
<body>
	<%@include file="headers.jsp" %>
    <div class="register-card">
        <div class="register-header c-head">
            <i class="fa-solid fa-user-plus"></i>
            <h3 class="mt-2">Register</h3>
            <p class="text-muted">Create your account</p>
        </div>
        <%
        	String success = (String)request.getAttribute("success");
        	if(success != null)
        	{
        	
        %>
        		<div class="alert alert-success text-center mb-2"><%=success%></div>
        <%
        	}
        %>

        <!-- Registration Form -->
        <form action="registerServlet" method="POST">
            
            <!-- Username -->
            <div class="form-group">
                <!-- <i class="fa-solid fa-user input-icon"></i> -->
                <label>UserName: </label>${nameErr}
                <input type="text" name="username" class="form-control">
            </div>

            <!-- Email -->
            <div class="form-group">
                <!-- <i class="fa-solid fa-envelope input-icon"></i> -->
                <label>Email: </label>${emailErr}
                <input type="email" name="email" class="form-control">
            </div>

            <!-- Password -->
            <div class="form-group">
                <!-- <i class="fa-solid fa-lock input-icon"></i> -->
                <label>Password: </label>${pwdErr}
                <input type="password" name="password" class="form-control">
            </div>

            <!-- Register Button -->
            <button type="submit" class="btn btn-register btn-primary">Register</button>
        </form>

        <!-- Login Link -->
        <a href="login.jsp" class="login-link">Already have an account? Login</a>
    </div>

    <!-- Bootstrap JS Bundle -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
