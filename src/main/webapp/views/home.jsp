<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Chào mừng đến trang chủ</h1>
	<%
    	String username = (String) request.getAttribute("username");

        if (username == null || username.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        var listcate = request.getAttribute("listcate");
    %>
	<h1>
		Xin chào
		<%= username %>
		đã đến trang web
	</h1>
	<p class="text-center mt-3">
	<form action="/bai1/admin/category/add" method="get"
		style="display: inline;">
		<button type="submit" class="btn btn-link p-0 m-0">Thêm Category</button>
	</form>
	</p>
	<table>
		<tr>
			<th>STT</th>
			<th>Images</th>
			<th>CategoryID</th>
			<th>CategoryName</th>
			<th>Status</th>
			<th>Action</th>
		</tr>
		<c:forEach items="${listcate}" var="cate" varStatus="STT">
			<tr>
				<td>${STT.index + 1}</td>
				<c:url value="/image?frame=${cate.images}" var="imageUrl"></c:url>
                <td><img height="150" width="200" src="${imageUrl}"/></td>
				<td>${cate.categoryid}</td>
				<td>${cate.categoryname}</td>
				<td>${cate.status}</td>
				<td><a
					href="<c:url value='/admin/category/delete?id=${cate.categoryid}'/>">Delete</a><a
					href="<c:url value='/admin/category/edit?id=${cate.categoryid}'/>">Update</a>
				</td>
			</tr>
		</c:forEach>
	</table>
	<p class="text-center mt-3">
	<form action="/bai1/logout" method="get"
		style="display: inline;">
		<button type="submit" class="btn btn-link p-0 m-0">Đăng xuất</button>
	</form>
	</p>
</body>
</html>