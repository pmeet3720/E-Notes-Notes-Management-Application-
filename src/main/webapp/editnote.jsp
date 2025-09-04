<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Note</title>
    <!-- Bootstrap 5 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Font Awesome Icons -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <style>
        body {
            font-family: 'Poppins', sans-serif;
            background-image: url('assets/blogimage.jpg');
            background-repeat: no-repeat;
            background-size: cover;
            background-attachment: fixed;
            margin: 0;
            padding: 0;
            background-color: #f8f9fa;
            opacity:0.8;
        }

        .notediv {
            width: 55%;
            background-color: #fff;
            padding: 30px;
            box-shadow: 0px 6px 20px rgba(0, 0, 0, 0.2);
            margin: 3% auto;
            border-radius: 12px;
        }

        .form-label {
            font-weight: 600;
            color: #333;
        }

        .heading {
            text-align: center;
            margin-bottom: 20px;
            font-weight: bold;
            color: #0d6efd;
        }

        textarea {
            resize: vertical;
            min-height: 150px;
        }

        .btn-submit {
            width: 100%;
            font-weight: 600;
            padding: 10px;
            border-radius: 8px;
            transition: 0.3s;
        }

        .btn-submit:hover {
            background-color: #084298;
        }

        .icon-heading {
            font-size: 28px;
            margin-right: 8px;
            color: #0d6efd;
        }
    </style>
</head>
<body>
    <%
        String username1 = (String) session.getAttribute("username");
        if (username1 == null) {
            response.sendRedirect("login.jsp");
        }
    %>
    <%@include file="headers.jsp"%>

    <!-- Note Form Card -->
    <div class="container notediv shadow-lg">
        <div class="text-center mb-4">
            <i class="fa-solid fa-note-sticky icon-heading"></i>
            <h2 class="heading d-inline">Edit Note</h2>
        </div>
        <form action="updateNoteServlet" method="POST">
        
        	<!-- ID -->
            <div class="mb-3">
                <label for="id" class="form-label">ID:</label>
                <input type="text" name="id" id="id" class="form-control" value="${unbean.id}" readonly="readonly">
            </div>
            
            <!-- Title -->
            <div class="mb-3">
                <label for="title" class="form-label">Title:</label>${titleErr}
                <input type="text" name="title" id="title" class="form-control" placeholder="Enter note title" value="${unbean.title}">
            </div>

            <!-- Description -->
            <div class="mb-3">
                <label for="description" class="form-label">Description:</label>${descErr}
                <textarea name="description" id="description" class="form-control" placeholder="Write your note description here...">${unbean.description}</textarea>
            </div>

            <!-- Submit Button -->
            <div>
                <button type="submit" class="btn btn-primary btn-submit">
                     Edit Note
                </button>
            </div>
            <%
            	String editSuccess = (String)request.getAttribute("editSuccess");
            	if(editSuccess != null)
            	{
            %>
            		<div class="alert alert-success text-center mb-2 mt-3"><%=editSuccess%></div>
            <%	
            	}
            		
            %>
      
        </form>
    </div>

    <!-- Bootstrap JS Bundle -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

