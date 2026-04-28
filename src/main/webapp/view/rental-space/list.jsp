<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Danh sách mặt bằng</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/assets/css/style.css" rel="stylesheet">
</head>
<body>
<div class="container py-4">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2 class="mb-0">Mặt bằng cho thuê TComplex</h2>
        <a class="btn btn-primary" href="${pageContext.request.contextPath}/rental-spaces?action=create">Thêm mới</a>
    </div>

    <form method="get" action="${pageContext.request.contextPath}/rental-spaces" class="card shadow-sm p-3 mb-4">
        <div class="row g-3 align-items-end">
            <div class="col-md-4">
                <label class="form-label">Loại mặt bằng</label>
                <select name="officeType" class="form-select">
                    <option value="">Tất cả</option>
                    <option value="Văn phòng chia sẻ" <c:if test="${officeType eq 'Văn phòng chia sẻ'}">selected</c:if>>Văn phòng chia sẻ</option>
                    <option value="Văn phòng trọn gói" <c:if test="${officeType eq 'Văn phòng trọn gói'}">selected</c:if>>Văn phòng trọn gói</option>
                </select>
            </div>
            <div class="col-md-4">
                <label class="form-label">Giá tiền tối đa</label>
                <input type="number" min="0" name="maxPrice" value="${maxPrice}" class="form-control" placeholder="Ví dụ: 5000000">
            </div>
            <div class="col-md-2">
                <label class="form-label">Tầng</label>
                <select name="floor" class="form-select">
                    <option value="">Tất cả</option>
                    <c:forEach begin="1" end="15" var="i">
                        <option value="${i}" <c:if test="${floor == i}">selected</c:if>>${i}</option>
                    </c:forEach>
                </select>
            </div>
            <div class="col-md-2">
                <button class="btn btn-dark w-100" type="submit">Tìm kiếm</button>
            </div>
        </div>
    </form>

    <div class="card shadow-sm">
        <div class="table-responsive">
            <table class="table table-striped table-hover mb-0">
                <thead class="table-dark">
                <tr>
                    <th>Mã MB</th>
                    <th>Diện tích</th>
                    <th>Trạng thái</th>
                    <th>Tầng</th>
                    <th>Loại văn phòng</th>
                    <th>Giá cho thuê</th>
                    <th>Ngày bắt đầu</th>
                    <th>Ngày kết thúc</th>
                    <th></th>
                </tr>
                </thead>
                <tbody>
                <c:choose>
                    <c:when test="${empty rentalSpaces}">
                        <tr>
                            <td colspan="9" class="text-center py-4">Không có dữ liệu.</td>
                        </tr>
                    </c:when>
                    <c:otherwise>
                        <c:forEach items="${rentalSpaces}" var="space">
                            <tr>
                                <td>${space.code}</td>
                                <td>${space.area}</td>
                                <td>${space.status}</td>
                                <td>${space.floor}</td>
                                <td>${space.officeType}</td>
                                <td>${space.rentPrice}</td>
                                <td>${space.startDateDisplay}</td>
                                <td>${space.endDateDisplay}</td>
                                <td class="text-end">
                                    <a class="btn btn-sm btn-outline-danger"
                                       href="${pageContext.request.contextPath}/rental-spaces?action=delete&code=${space.code}">Xóa</a>
                                </td>
                            </tr>
                        </c:forEach>
                    </c:otherwise>
                </c:choose>
                </tbody>
            </table>
        </div>
    </div>
</div>
</body>
</html>
