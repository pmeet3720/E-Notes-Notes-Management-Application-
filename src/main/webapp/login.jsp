<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login</title>
    <!-- Bootstrap 5 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Font Awesome CDN -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">

    <style>
        body {
            font-family: 'Poppins', sans-serif;
            background: #f0f2f5;
            height: 100vh;
            margin: 0;
        }

        .login-card {
            width: 400px;
            background: #fff;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0px 6px 15px rgba(0, 0, 0, 0.2);
            margin: 5% 38%;
        }

        .login-header {
            text-align: center;
            margin-bottom: 20px;
        }

        .login-header i {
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
            margin-bottom: 20px;
        }

        .btn-login {
            width: 100%;
            background: #0d6efd;
            color: white;
            font-weight: 600;
            height: 45px;
            border-radius: 8px;
            transition: 0.3s;
        }

        .btn-login:hover {
            background: #0b5ed7;
        }

        .register-link {
            display: block;
            text-align: center;
            margin-top: 15px;
        }
    </style>
</head>
<body>
	<%@include file="headers.jsp" %>
    <div class="login-card">
        <div class="login-header">
            <i class="fa-solid fa-user-circle"></i>
            <h3 class="mt-2">Login</h3>
            <p class="text-muted">Sign in to your account</p>
        </div>
        
        <%
        	String loginCrdErr = (String)request.getAttribute("loginCrdErr");
        	String logoutSuccess = (String)request.getAttribute("logoutSuccess");
        	if(loginCrdErr != null)
        	{
        		
        %>
        		<div class="alert alert-success text-center mb-2"><%=loginCrdErr%></div>
        <%
        	}
        	if(logoutSuccess != null)
        	{
        %>
        		<div class="alert alert-success text-center mb-2"><%=logoutSuccess%></div>
        <%
        	}
        %>

        <!-- Login Form -->
        <form action="loginServlet" method="POST">
            <!-- Email -->
            <div class="form-group">
                <!-- <i class="fa-solid fa-envelope input-icon"></i> -->
                <label>Email: </label>
                <input type="email" name="email" class="form-control">
            </div>

            <!-- Password -->
            <div class="form-group">
                <!-- <i class="fa-solid fa-lock input-icon"></i> -->
                <label>Password: </label>
                <input type="password" name="password" class="form-control">
            </div>

            <!-- Submit Button -->
            <button type="submit" class="btn btn-login btn-primary">Login</button>
        </form>

        <!-- Register Link -->
        <a href="register.jsp" class="register-link">Don't have an account? Register</a>
    </div>

    <!-- Bootstrap JS Bundle -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
