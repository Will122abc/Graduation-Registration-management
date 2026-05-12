<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <title>Quản lý Đồ án</title>
        <meta name="viewport" content="width=device-width, initial-scale=1.0">

        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">
    </head>

    <body>

        <div class="container my-4">

            <!-- HEADER -->
            <div class="d-flex justify-content-between align-items-center mb-4 bg-white p-3 rounded-2 shadow-sm border">

                <div class="d-flex align-items-center">
                    <img src="https://diendantructuyen.com/wp-content/uploads/2025/06/logo-truong-dai-hoc-fpt-vector-2.jpg"
                         style="max-height:40px;">
                    <div class="vr mx-3"></div>
                    <h5 class="fw-bold mb-0">QUẢN LÝ ĐỒ ÁN</h5>
                </div>

                <div>
                    <a href="admin" class="btn btn-outline-secondary btn-sm">
                        <i class="bi bi-arrow-left"></i> Quay lại
                    </a>
                </div>

            </div>

            <!-- TABLE -->
            <div class="card p-4 shadow-sm">

                <h5 class="fw-bold text-danger mb-3">DANH SÁCH ĐỒ ÁN</h5>

                <!-- SEARCH -->
                <form action="manageProject" method="get" class="d-flex mb-3">
                    <input type="text"
                           name="keyword"
                           value="${keyword}"
                           class="form-control form-control-sm"
                           placeholder="Tìm sinh viên / đề tài">
                    <button class="btn btn-outline-primary btn-sm ms-2">
                        <i class="bi bi-search"></i>
                    </button>
                </form>

                <table class="table table-bordered table-hover align-middle">

                    <thead class="table-light">
                        <tr>
                            <th>MSSV</th>
                            <th>Sinh viên</th>
                            <th>Đề tài</th>
                            <th>Giảng viên hướng dẫn</th>
                            <th class="text-center">Trạng thái</th>
                            <th class="text-center">Thao tác</th>
                        </tr>
                    </thead>

                    <tbody>

                        <c:forEach var="p" items="${listManageProject}">
                            <tr>

                                <td>${p.student_code}</td>

                                <td>${p.fullname}</td>

                                <td>${p.project_name}</td>

                                <td>
                                    <span class="badge bg-success-subtle text-success border border-success">
                                        ${p.teacher_name}
                                    </span>
                                </td>

                                <!-- STATUS -->
                                <td class="text-center">
                                    <c:choose>
                                        <c:when test="${p.status == 1}">
                                            <span class="badge bg-warning-subtle text-warning border border-warning">
                                                <i class="bi bi-hourglass-split me-1"></i>Đang tiến hành
                                            </span>
                                        </c:when>
                                        <c:when test="${p.status == 2}">
                                            <span class="badge bg-success-subtle text-success border border-success">
                                                <i class="bi bi-patch-check me-1"></i>Bảo vệ xong
                                            </span>
                                        </c:when>
                                        
                                    </c:choose>
                                </td>

                                <td class="text-center">

                                    <!-- VIEW -->
                                    <a href="viewManageProject?id=${p.project_id}"
                                       class="btn btn-sm btn-outline-primary me-1"
                                       title="Xem chi tiết">
                                        <i class="bi bi-eye"></i>
                                    </a>

                                    <!-- DELETE -->
                                    <a href="deleteManageProject?id=${p.project_id}"
                                       class="btn btn-sm btn-outline-danger"
                                       onclick="return confirm('Bạn chắc chắn muốn xóa đồ án này?')"
                                       title="Xóa">
                                        <i class="bi bi-trash"></i>
                                    </a>

                                </td>

                            </tr>
                        </c:forEach>

                        <c:if test="${empty listManageProject}">
                            <tr>
                                <td colspan="6" class="text-center text-muted">
                                    Chưa có đồ án nào.
                                </td>
                            </tr>
                        </c:if>

                    </tbody>

                </table>

            </div>

        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

    </body>
</html>