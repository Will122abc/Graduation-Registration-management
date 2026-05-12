<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Danh sách đồ án</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet">
        <link rel="stylesheet" href="css/home.css">
        <link rel="stylesheet" href="css/teacherproject.css">
         <link rel="stylesheet" href="css/mobile.css">
    </head>
    <body>

        <jsp:include page="headerTeacher.jsp" />

        <div class="main-content container my-5">

            <div class="d-flex justify-content-between align-items-center mb-4">
                <h4 class="text-danger fw-bold mb-0">
                    <i class="bi bi-journal-check me-2"></i>
                    DANH SÁCH ĐỒ ÁN PHỤ TRÁCH
                </h4>
                <span class="badge bg-danger fs-6">
                    ${list.size()} đồ án
                </span>
            </div>

            <div class="card shadow-sm border-0">
                <div class="card-body p-0">
                    <table class="table table-bordered table-hover align-middle mb-0">
                        <thead class="table-danger">
                            <tr>
                                <th>MSSV</th>
                                <th>Sinh viên</th>
                                <th>Đề tài</th>
                                <th class="text-center">Điểm</th>
                                <th class="text-center">Trạng thái</th>
                                <th class="text-center">Thời gian</th>
                                <th class="text-center">Thao tác</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach items="${listT}" var="p">
                                <tr>
                                    <td><strong>${p.student_code}</strong></td>
                                    <td>${p.student_name}</td>
                                    <td>${p.project_name}</td>
                                    <td class="text-center">
                                        <c:choose>
                                            <c:when test="${p.score != null && p.score != 0}">
                                                <span class="badge bg-primary fs-6">${p.score}</span>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="text-muted">--</span>
                                            </c:otherwise>
                                        </c:choose>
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

                                    <td class="text-center">${p.time}</td>
                                    <td class="text-center">
                                        <a href="ViewTeacher?id=${p.project_id}"
                                           class="btn btn-sm btn-outline-primary">
                                            <i class="bi bi-eye me-1"></i>Xem / Chấm điểm
                                        </a>
                                    </td>
                                </tr>
                            </c:forEach>

                            <c:if test="${empty listT}">
                                <tr>
                                    <td colspan="7" class="text-center text-muted py-4">
                                        <i class="bi bi-inbox fs-4 d-block mb-2"></i>
                                        Chưa có đồ án nào được phân công
                                    </td>
                                </tr>
                            </c:if>
                        </tbody>
                    </table>
                </div>
            </div>

        </div>
<div class="mt-5">
    <jsp:include page="footer.jsp" />
</div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>