<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi" style="height: 100%;">
    <head>
        <meta charset="UTF-8">
        <title>Danh sách đồ án</title>
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">
    </head>
    <body style="display: flex; flex-direction: column; min-height: 100vh; margin: 0;">

        <jsp:include page="header.jsp"/>

        <div class="container my-4" style="flex: 1;">

            <ul class="nav nav-tabs mb-4" id="adminTab" role="tablist">
                <li class="nav-item" role="presentation">
                    <button class="nav-link active fw-bold"
                            id="projects-tab"
                            data-bs-toggle="tab"
                            data-bs-target="#projects"
                            type="button"
                            role="tab">
                        <i class="bi bi-journal-check me-2"></i>
                        Đồ án
                    </button>
                </li>
            </ul>

            <div class="tab-content" id="adminTabContent">
                <div class="tab-pane fade show active" id="projects" role="tabpanel">
                    <div class="card p-4 shadow-sm">

                        <div class="d-flex justify-content-between mb-3">
                            <h5 class="fw-bold text-danger">DANH SÁCH ĐỒ ÁN</h5>
                        </div>

                        <table class="table table-bordered table-hover align-middle">
                            <thead class="table-light">
                                <tr>
                                    <th>MSSV</th>
                                    <th>Sinh viên</th>
                                    <th>Đề tài</th>
                                    <th class="text-center">Trạng thái</th>
                                    <th class="text-center">Thao tác</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="a" items="${listProject}">
                                    <tr>
                                        <td>${a.leader_code}</td>
                                        <td>${a.leader_name}</td>
                                        <td>${a.project_name}</td>
                                        <td class="text-center">
                                            <c:choose>
                                                <c:when test="${a.status == 0}">
                                                    <span class="badge bg-warning-subtle text-warning border border-warning">
                                                        Chờ Duyệt
                                                    </span>
                                                </c:when>
                                                <c:when test="${a.status == 1}">
                                                    <span class="badge bg-success-subtle text-success border border-success">
                                                        Đã Duyệt
                                                    </span>
                                                </c:when>
                                                <c:when test="${a.status == 2}">
                                                    <span class="badge bg-danger-subtle text-danger border border-danger">
                                                        Từ Chối
                                                    </span>
                                                </c:when>
                                            </c:choose>
                                        </td>
                                        <td class="text-center">
                                            <a href="projectdetail?id=${a.getRequest_id()}"
                                               class="btn btn-sm btn-outline-primary">
                                                <i class="bi bi-eye"></i> Xem
                                            </a>
                                        </td>
                                    </tr>
                                </c:forEach>
                                <c:if test="${empty listProject}">
                                    <tr>
                                        <td colspan="5" class="text-center text-muted">
                                            Chưa có đồ án nào.
                                        </td>
                                    </tr>
                                </c:if>
                            </tbody>
                        </table>

                    </div>
                </div>
            </div>

        </div>

        <jsp:include page="footer.jsp"/>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>
