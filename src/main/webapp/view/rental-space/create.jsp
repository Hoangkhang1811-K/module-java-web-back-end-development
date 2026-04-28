<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Thêm mặt bằng</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/assets/css/style.css" rel="stylesheet">
</head>
<body>
<div class="container py-4">
    <div class="row justify-content-center">
        <div class="col-lg-8">
            <div class="card shadow-sm">
                <div class="card-body p-4">
                    <h2 class="mb-4">Thêm mới mặt bằng</h2>

                    <c:if test="${not empty errors}">
                        <div class="alert alert-danger">
                            <ul class="mb-0">
                                <c:forEach items="${errors}" var="error">
                                    <li>${error}</li>
                                </c:forEach>
                            </ul>
                        </div>
                    </c:if>

                    <form method="post" action="${pageContext.request.contextPath}/rental-spaces" class="row g-3">
                        <input type="hidden" name="action" value="create">

                        <div class="col-md-6">
                            <label class="form-label">Mã mặt bằng (*)</label>
                            <input type="text" name="code" value="${rentalSpace.code}" class="form-control"
                                   pattern="[A-Z0-9]{3}-[A-Z0-9]{2}-[A-Z0-9]{2}" required>
                        </div>
                        <div class="col-md-6">
                            <label class="form-label">Diện tích (*)</label>
                            <input type="number" step="0.1" min="20.1" name="area" value="${rentalSpace.area}"
                                   class="form-control" required>
                        </div>
                        <div class="col-md-6">
                            <label class="form-label">Trạng thái (*)</label>
                            <select name="status" class="form-select" required>
                                <option value="Trống" <c:if test="${rentalSpace.status eq 'Trống'}">selected</c:if>>Trống</option>
                                <option value="Hạ tầng" <c:if test="${rentalSpace.status eq 'Hạ tầng'}">selected</c:if>>Hạ tầng</option>
                                <option value="Đầy đủ" <c:if test="${rentalSpace.status eq 'Đầy đủ'}">selected</c:if>>Đầy đủ</option>
                            </select>
                        </div>
                        <div class="col-md-6">
                            <label class="form-label">Tầng (*)</label>
                            <select name="floor" class="form-select" required>
                                <c:forEach begin="1" end="15" var="i">
                                    <option value="${i}" <c:if test="${rentalSpace.floor == i}">selected</c:if>>${i}</option>
                                </c:forEach>
                            </select>
                        </div>
                        <div class="col-md-6">
                            <label class="form-label">Loại văn phòng (*)</label>
                            <select name="officeType" class="form-select" required>
                                <option value="Văn phòng chia sẻ" <c:if test="${rentalSpace.officeType eq 'Văn phòng chia sẻ'}">selected</c:if>>Văn phòng chia sẻ</option>
                                <option value="Văn phòng trọn gói" <c:if test="${rentalSpace.officeType eq 'Văn phòng trọn gói'}">selected</c:if>>Văn phòng trọn gói</option>
                            </select>
                        </div>
                        <div class="col-md-6">
                            <label class="form-label">Giá cho thuê (*)</label>
                            <input type="number" min="1000001" name="rentPrice" value="${rentalSpace.rentPrice}"
                                   class="form-control" required>
                        </div>
                        <div class="col-12">
                            <label class="form-label">Mô tả chi tiết</label>
                            <textarea name="description" rows="3" class="form-control">${rentalSpace.description}</textarea>
                        </div>
                        <div class="col-md-6">
                            <label class="form-label">Ngày bắt đầu (*)</label>
                            <input type="date" name="startDate" value="${rentalSpace.startDate}" class="form-control" required>
                        </div>
                        <div class="col-md-6">
                            <label class="form-label">Ngày kết thúc (*)</label>
                            <input type="date" name="endDate" value="${rentalSpace.endDate}" class="form-control" required>
                        </div>
                        <div class="col-12 d-flex gap-2 justify-content-end">
                            <a class="btn btn-outline-secondary" href="${pageContext.request.contextPath}/rental-spaces">Hủy</a>
                            <button class="btn btn-primary" type="submit">Lưu</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>
