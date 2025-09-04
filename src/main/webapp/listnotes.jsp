<%@page import="java.text.SimpleDateFormat"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.List"%>
<%@page import="com.royal.bean.UserNoteBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>My Notes</title>
<!-- Bootstrap 5 CSS -->
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<!-- Font Awesome Icons -->
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">

<style>
body {
	font-family: 'Poppins', sans-serif;
	background-image: url('assets/blogimage.jpg');
	background-size: cover;
	background-attachment: fixed;
	background-repeat: no-repeat;
	margin: 0;
	padding: 0;
	opacity: 0.8;
}

.notes-container {
	margin-top: 30px;
}

.card {
	background-color: rgba(255, 255, 255, 0.88);
	box-shadow: 0 6px 18px rgba(0, 0, 0, 0.2);
	border-radius: 12px;
	transition: all 0.3s ease-in-out;
}

.card:hover {
	transform: scale(1.03);
	box-shadow: 0 8px 24px rgba(0, 0, 0, 0.25);
}

.card-title {
	font-size: 20px;
	font-weight: 600;
	color: #0d6efd;
}

.card-text {
	color: #333;
	font-size: 15px;
	line-height: 1.5;
}

.note-icon {
	color: #0d6efd;
	margin-right: 8px;
	font-size: 18px;
}

.no-notes {
	text-align: center;
	font-size: 18px;
	color: #fff;
	background-color: rgba(0, 0, 0, 0.4);
	padding: 15px;
	border-radius: 10px;
	margin-top: 20px;
}
</style>
</head>
<body>

	<%@include file="headers.jsp"%>
	
	<%
		String successDelete = (String)request.getAttribute("successDelete");
		if(successDelete != null){
			
	%>
			<div class="alert alert-success text-center mb-2 mt-3"><%=successDelete%></div>
	<%
		}
			
	%>

	<div class="container notes-container">
		<div class="row g-4">
			<%
			ArrayList<UserNoteBean> notes = (ArrayList<UserNoteBean>) request.getAttribute("notes");

			if (notes != null && !notes.isEmpty()) {
				SimpleDateFormat  sdf = new SimpleDateFormat("dd-MMM-yyyy");
				for (int i = 0; i < notes.size(); i++) {
					UserNoteBean unbean = notes.get(i);
			%>
			<div class="col-md-6 col-lg-4">
				<div class="card p-3 h-100">
					<div class="card-body">
						<h5 class="card-title">
							<i class="fa-solid fa-note-sticky note-icon"></i>
							<%=unbean.getTitle()%>
						</h5>
						<!-- Date Display -->
                        <p class="date-field">
                            <i class="fa-regular fa-calendar-days me-1"></i>
                            <%= unbean.getNotedate() != null ? sdf.format(unbean.getNotedate()) : "N/A" %>
                        </p>
						<p class="card-text"><%=unbean.getDescription()%></p>
					</div>
					<div class="card-body">
						<a href="editNoteServlet?id=<%=unbean.getId()%>"
							class="icon-btn edit-icon" title="Edit"><i
							class="fas fa-edit"></i></a> <a
							href="deleteNoteServlet?id=<%=unbean.getId()%>"
							class="icon-btn delete-icon ms-3" title="Delete"
							onclick="return confirm('Are you sure you want to delete this Note?');">
							<i class="fas fa-trash-alt"></i>
						</a>
					</div>
				</div>

			</div>
			<%
			}
			} else {
			%>
			<div class="no-notes">
				<i class="fa-solid fa-circle-info"></i> No notes found. <a
					href="addnote.jsp" class="btn btn-warning btn-sm ms-2">Add One</a>
			</div>
			<%
			}
			%>
		</div>
	</div>

	<!-- Bootstrap JS -->
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
