<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Lỗi hệ thống</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container py-5">
    <div class="row justify-content-center">
        <div class="col-lg-8">
            <div class="alert alert-danger">
                <h4 class="mb-3">Ứng dụng gặp lỗi</h4>
                <p class="mb-2">${errorMessage}</p>
                <p class="mb-0">Kiểm tra lại cấu hình MySQL, dữ liệu và phiên bản Tomcat.</p>
            </div>
            <a class="btn btn-primary" href="${pageContext.request.contextPath}/rental-spaces">Quay lại danh sách</a>
        </div>
    </div>
</div>
</body>
</html>
