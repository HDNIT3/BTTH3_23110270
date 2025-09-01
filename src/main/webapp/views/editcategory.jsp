<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
 <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
	<form action="/bai1/admin/category/edit" method="post" enctype="multipart/form-data">
		<label>Nhập tên</label>
		<input type="hidden" name="id" value="${id}">
	    <input type="text" name="name" value="${name}"/>
	    <label>Nhập status</label>
	    <input type="text" name="status" value="${status}"/>
	    <div class="mb-3">
            <label for="image" class="form-label">Upload Image</label>
            <input type="file" class="form-control" id="image" name="images" accept="image/*">
        </div>
        <c:url value="/image?frame=${images}" var="imageUrl"></c:url>
        <td><img height="150" width="200" src="${imageUrl}"/></td>
	    <button type="submit">Sửa Category</button>
	</form>
</body>
</html>