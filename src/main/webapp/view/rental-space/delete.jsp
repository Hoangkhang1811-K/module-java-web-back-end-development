<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Xóa mặt bằng</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container py-5">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="card shadow-sm">
                <div class="card-body p-4">
                    <h3 class="mb-3">Xác nhận xóa</h3>
                    <c:choose>
                        <c:when test="${empty rentalSpace}">
                            <p class="mb-3">Không tìm thấy mặt bằng cần xóa.</p>
                            <a class="btn btn-secondary" href="${pageContext.request.contextPath}/rental-spaces">Quay lại</a>
                        </c:when>
                        <c:otherwise>
                            <p>Bạn có chắc chắn muốn xóa mặt bằng với mã <strong>${rentalSpace.code}</strong> không?</p>
                            <form method="post" action="${pageContext.request.contextPath}/rental-spaces" class="d-flex gap-2 justify-content-end">
                                <input type="hidden" name="action" value="delete">
                                <input type="hidden" name="code" value="${rentalSpace.code}">
                                <a class="btn btn-outline-secondary" href="${pageContext.request.contextPath}/rental-spaces">No</a>
                                <button class="btn btn-danger" type="submit">Yes</button>
                            </form>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>
