<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
 <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
	<form action="/bai1/admin/category/add" method="post" enctype="multipart/form-data">
		<label>Nhập tên</label>
	    <input type="text" name="name"/>
	    <label>Nhập status</label>
	    <input type="text" name="status"/>
	    <div class="mb-3">
            <label for="image" class="form-label">Upload Image</label>
            <input type="file" class="form-control" id="image" name="images" accept="image/*">
        </div>
	    <button type="submit">Thêm Category</button>
	</form>
</body>
</html>