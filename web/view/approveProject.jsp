<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Tìm kiếm giáo viên</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">
    </head>
    <body>
        <jsp:include page="header.jsp"/>

        <div class="container my-5">
            <div class="card shadow-sm border-0 rounded-4">
                <div class="card-body p-4">

                    <h4 class="fw-bold mb-4">
                        <i class="bi bi-person-badge text-success me-2"></i>
                        Tìm kiếm giáo viên
                    </h4>

                   
                    <c:if test="${not empty error}">
                        <div class="alert alert-danger fw-bold">
                            <i class="bi bi-exclamation-triangle-fill me-2"></i>
                            ${error}
                        </div>
                    </c:if>

                    
                    <form action="approveProject" method="get" class="mb-4">
                        <input type="hidden" name="id" value="${request_id}">
                        <div class="row g-2">
                            <div class="col-md-4">
                                <select name="majorId" class="form-select">
                                    <c:forEach var="m" items="${majorlist}">
                                        <option value="${m.majorID}"
                                                ${m.majorID == majorId ? 'selected' : ''}>
                                            ${m.major_name}
                                        </option>
                                    </c:forEach>
                                </select>
                            </div>
                            <div class="col-md-4">
                                <button type="submit" class="btn btn-danger w-100">
                                    <i class="bi bi-search me-1"></i> Tìm kiếm
                                </button>
                            </div>
                        </div>
                    </form>

                    <!-- Danh sách giáo viên -->
                    <table class="table table-bordered table-hover align-middle">
                        <thead class="table-light">
                            <tr>
                                <th>Mã GV</th>
                                <th>Họ và tên</th>
                                <th>Email</th>
                                <th>Chuyên ngành</th>
                                <th>Mô tả</th>
                                <th class="text-center">Thao tác</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="t" items="${listTeachers}">
                                <tr>
                                    <td>${t.teacherCode}</td>
                                    <td>${t.fullName}</td>
                                    <td>${t.email}</td>

                                    <td> <c:forEach var="m" items="${majorlist}">
                                            <c:if test="${t.majorId == m.majorID}"> ${m.major_name}</c:if>
                                        </c:forEach></td>
                                    <td>${t.description}</td>
                                    <td class="text-center">
                                        <form action="approveProject" method="post">
                                            <input type="hidden" name="id" value="${request_id}">
                                            <input type="hidden" name="sid" value="${sid}">
                                            <input type="hidden" name="id" value="${request_id}">
                                            <input type="hidden" name="teacherId" value="${t.teacherId}">
                                            <button type="submit" class="btn btn-sm btn-success"
                                                    onclick="return confirm('Xác nhận thêm giáo viên này vào đồ án?')">
                                                <i class="bi bi-plus-circle me-1"></i> Thêm giáo viên
                                            </button>
                                        </form>
                                    </td>
                                </tr>
                            </c:forEach>

                            <c:if test="${empty listTeachers}">
                                <tr>
                                    <td colspan="6" class="text-center text-muted">
                                        Không tìm thấy giáo viên nào.
                                    </td>
                                </tr>
                            </c:if>
                        </tbody>
                    </table>

                    <div class="text-end mt-3">
                        <a href="admin" class="btn btn-secondary">
                            <i class="bi bi-arrow-left me-1"></i> Quay lại
                        </a>
                    </div>

                </div>
            </div>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>
