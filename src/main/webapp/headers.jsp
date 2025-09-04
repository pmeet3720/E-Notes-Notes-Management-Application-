<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Navbar Page</title>
    <!-- Bootstrap 5 CDN -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <style>
        body {
            font-family: 'Poppins', sans-serif;
            background-color: #f8f9fa;
        }
        nav {
            height: 80px;
        }
        .navbar {
            box-shadow: 0px 4px 10px rgba(0, 0, 0, 0.2);
        }
        .navbar-brand {
            font-weight: bold;
            color: #fff !important;
        }
        .nav-link {
            font-weight: 500;
            color: #fff !important;
            transition: 0.3s;
        }
        .nav-link:hover {
            color: #ffc107 !important;
        }
        .btn-outline-light:hover {
            color: #000;
            background-color: #ffc107;
            border-color: #ffc107;
        }
        .btn-logout {
            margin-left: 15px;
            font-weight: bold;
        }
    </style>
</head>
<body>
    <!-- Navbar Start -->
    <nav class="navbar navbar-expand-lg navbar-dark bg-primary sticky-top">
        <div class="container-fluid">
            <!-- Brand / Logo -->
            <a class="navbar-brand" href="#">E-Notes</a>

            <!-- Mobile Hamburger Button -->
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarSupportedContent"
                aria-controls="navbarSupportedContent" aria-expanded="false" aria-label="Toggle navigation">
                <span class="navbar-toggler-icon"></span>
            </button>

            <!-- Navbar Links & Search -->
            <div class="collapse navbar-collapse" id="navbarSupportedContent">
                <!-- Navigation Links -->
                <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                    <li class="nav-item">
                        <a class="nav-link active" aria-current="page" href="index.jsp">Home</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="addnote.jsp">Add Note</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="listNoteServlet">View Note</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="login.jsp">Login</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="register.jsp">Register</a>
                    </li>
                </ul>

                <!-- Search Bar -->
                <form class="d-flex" role="search" action="searchServlet" method="get">
                    <input class="form-control me-2" type="search" name="query" placeholder="Search" aria-label="Search">
                    <button class="btn btn-outline-light" type="submit">Search</button>
                </form>
                
                

                <!-- Username + Logout Button -->
				<%
				    String username = (String) session.getAttribute("username");
				    if (username != null) {
				%>
				    <div class="d-flex align-items-center ms-3">
				        <h5 class="mb-0 text-white fw-bold me-3 d-flex align-items-center">
				            <i class="fa-solid fa-user-circle me-2" style="font-size: 22px; color: #ffc107;"></i>
				            <%= username %>
				        </h5>
				
				        <!-- Logout Button -->
				        <a href="logoutServlet" class="btn btn-warning btn-sm fw-bold shadow-sm">Logout</a>
				    </div>
				<%
				    }
				%>

                
            </div>
        </div>
    </nav>
    <!-- Navbar End -->

    <!-- Optional Bootstrap JS Bundle -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
