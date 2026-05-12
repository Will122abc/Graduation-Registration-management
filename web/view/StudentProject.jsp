<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <title>Danh sách đồ án</title>
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/StudentProject.css">
      
<link rel="stylesheet" href="css/mobile.css">
    </head>
    <body>
        <jsp:include page="header.jsp"/>
        <div class="container my-5 main-content">
            <div class="text-center mb-4">
                <h3 class="title-project">DANH SÁCH ĐỒ ÁN</h3>
            </div>
       <div class="card-body">
    <div class="table-responsive">
        <table class="table table-bordered table-hover align-middle mb-0">
                        <thead>
                            <tr>
                                <th>MSSV</th>
                                <th>Sinh viên</th>
                                <th>Đề tài</th>
                                <th>Giảng viên</th>
                                <th class="text-center">Trạng thái</th>
                                <th class="text-center">Chi tiết</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="p" items="${listProject}">
                                <tr>
                                    <td>${p.student_code}</td>
                                    <td>${p.fullname}</td>
                                    <td>${p.project_name}</td>
                                    <td>${p.teacher_name}</td>
                                    <td class="text-center">
                                        <c:choose>
                                         
                                            <c:when test="${p.status == 1}">
                                                <span class="badge bg-primary">
                                                    <i class="bi bi-play-circle me-1"></i>Đang tiến hành
                                                </span>
                                            </c:when>
                                            <c:when test="${p.status == 2}">
                                                <span class="badge bg-success">
                                                    <i class="bi bi-patch-check me-1"></i>Bảo vệ xong
                                                </span>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="badge bg-secondary">
                                                    <i class="bi bi-question-circle me-1"></i>Không xác định
                                                </span>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>
                                    <td class="text-center">
                                        <a href="viewProjectStudent?id=${p.project_id}"
                                           class="btn btn-sm btn-outline-primary">
                                            <i class="bi bi-eye"></i> Xem
                                        </a>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
        <jsp:include page="footer.jsp"/>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>
