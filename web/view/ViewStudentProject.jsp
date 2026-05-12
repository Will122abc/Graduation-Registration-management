<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html lang="vi">

    <head>
        <meta charset="UTF-8">
        <title>Thông tin đồ án</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">
      
    </head>

    <body>
        <jsp:include page="header.jsp"/>

        <div class="container mt-4">
            <div class="card shadow-sm">
                <div class="card-body p-4">

                    <h4 class="text-danger fw-bold mb-4">
                        THÔNG TIN ĐỒ ÁN
                    </h4>

                    <!-- TAB NAVIGATION -->
                    <ul class="nav nav-tabs mb-4" id="projectTab" role="tablist">
                        <li class="nav-item" role="presentation">
                            <button type="button" class="nav-link active"
                                    id="project-tab"
                                    data-bs-toggle="tab"
                                    data-bs-target="#project"
                                    role="tab"
                                    aria-controls="project"
                                    aria-selected="true">
                                <i class="bi bi-journal-text me-1"></i>Thông tin đồ án
                            </button>
                        </li>
                        <li class="nav-item" role="presentation">
                            <button type="button" class="nav-link"
                                    id="teacher-tab"
                                    data-bs-toggle="tab"
                                    data-bs-target="#teacher"
                                    role="tab"
                                    aria-controls="teacher"
                                    aria-selected="false">
                                <i class="bi bi-person-badge me-1"></i>Giáo viên hướng dẫn
                            </button>
                        </li>
                    </ul>

                    <div class="tab-content" id="projectTabContent">

                        <!-- ================= PROJECT TAB ================= -->
                        <div class="tab-pane fade show active" id="project" role="tabpanel" aria-labelledby="project-tab">

                            <div class="row mb-3">
                                <div class="col-md-6">
                                    <label class="form-label fw-bold">Tên đề tài</label>
                                    <div class="form-control bg-light">${viewProject.project_name}</div>
                                </div>
                                <div class="col-md-6">
                                    <label class="form-label fw-bold">Chuyên ngành</label>
                                    <div class="form-control bg-light">${viewProject.major_project}</div>
                                </div>
                            </div>

                            <div class="row mb-3">
                                <div class="col-md-12">
                                    <label class="form-label fw-bold">Kỳ đăng ký</label>
                                    <div class="form-control bg-light">${viewProject.semester}</div>
                                </div>
                            </div>

                            <div class="row mb-4">
                                <div class="col-md-12">
                                    <label class="form-label fw-bold">Mô tả</label>
                                    <div class="form-control bg-light" style="min-height:80px">
                                        ${viewProject.description_project}
                                    </div>
                                </div>
                            </div>
                          
                            <h6 class="fw-bold mb-3">Danh sách thành viên</h6>
                            <table class="table table-bordered">
                                <thead class="table-light">
                                    <tr>
                                        <th>MSSV</th>
                                        <th>Tên sinh viên</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:choose>
                                        <c:when test="${not empty viewProject.member}">
                                            <c:forEach var="m" items="${viewProject.member}">
                                                <tr>
                                                    <td><c:out value="${m.student_code}"/></td>
                                                    <td><c:out value="${m.student_name}"/></td>
                                                </tr>
                                                
                                            </c:forEach>
                                        </c:when>
                                        <c:otherwise>
                                            <tr>
                                                <td colspan="2" class="text-center text-muted">Không có thành viên</td>
                                            </tr>
                                        </c:otherwise>
                                    </c:choose>
                                </tbody>
                            </table>

                            <c:if test="${viewProject.status == 2}">
                                <div class="row mt-4">
                                    <div class="col-md-3">
                                        <label class="form-label fw-bold">Điểm</label>
                                        <div class="form-control bg-light text-center">
                                            <span class="badge bg-success fs-6">${viewProject.score}</span>
                                        </div>
                                    </div>
                                </div>
                            </c:if>

                        </div>

                        <!-- ================= TEACHER TAB ================= -->
                        <div class="tab-pane fade" id="teacher" role="tabpanel" aria-labelledby="teacher-tab">
                            <div class="card border-0 bg-light">
                                <div class="card-body">

                                    <div class="row mb-3">
                                        <div class="col-md-6">
                                            <label class="form-label fw-bold">Mã giáo viên</label>
                                            <div class="form-control bg-white">${viewProject.teacher_code}</div>
                                        </div>
                                        <div class="col-md-6">
                                            <label class="form-label fw-bold">Tên giáo viên</label>
                                            <div class="form-control bg-white">${viewProject.teacher_name}</div>
                                        </div>
                                    </div>

                                    <div class="row mb-3">
                                        <div class="col-md-6">
                                            <label class="form-label fw-bold">Email</label>
                                            <div class="form-control bg-white">${viewProject.email}</div>
                                        </div>
                                        <div class="col-md-6">
                                            <label class="form-label fw-bold">Số điện thoại</label>
                                            <div class="form-control bg-white">${viewProject.phone}</div>
                                        </div>
                                    </div>

                                    <div class="row">
                                        <div class="col-md-12">
                                            <label class="form-label fw-bold">Mô tả</label>
                                            <div class="form-control bg-white" style="min-height:80px">
                                                ${viewProject.description_teacher}
                                            </div>
                                        </div>
                                    </div>

                                </div>
                            </div>
                        </div>

                    </div>

                    <div class="mt-4 text-end">
                        <a href="StudentProject?id=${sessionScope.account.accountId}" class="btn btn-secondary">
                            <i class="bi bi-arrow-left me-1"></i> Quay lại
                        </a>
                    </div>

                </div>
            </div>
        </div>

       
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>
