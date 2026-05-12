<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <title>Chỉnh sửa đồ án</title>

        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">

    </head>

    <body>
        <jsp:include page="headeradmin.jsp" />
        <div class="container mt-4">

            <div class="card shadow-sm">

                <div class="card-body p-4">

                    <h4 class="text-danger fw-bold mb-4">
                        CHỈNH SỬA ĐỒ ÁN
                    </h4>

                    <form action="viewManageProject" method="post">

                        <input type="hidden" name="projectId" value="${project.project_id}">

                        <!-- Tên đề tài + Major -->
                        <div class="row mb-3">

                            <div class="col-md-6">
                                <label class="form-label fw-bold">Tên đề tài</label>
                                <input type="text"
                                       class="form-control"
                                       value="${project.project_name}"
                                       readonly>
                            </div>

                            <div class="col-md-6">
                                <label class="form-label fw-bold">Chuyên ngành</label>
                                <input type="text"
                                       class="form-control"
                                       value="${project.major}"
                                       readonly>
                            </div>

                        </div>


                        <!-- Giáo viên hướng dẫn -->
                        <div class="row mb-3">

                            <div class="col-md-12">

                                <label class="form-label fw-bold">
                                    Giáo viên hướng dẫn
                                </label>
                                <select name="teacher_id" class="form-select">
                                    <c:forEach var="c" items="${listTeacher}">
                                        <c:if test="${project.teacher_id == c.teacher_id}">
                                            <option value="${c.teacher_id}" selected>
                                                ${c.teacher_name} - ${c.teacher_major}
                                            </option>
                                        </c:if>
                                        <c:if test="${project.teacher_id != c.teacher_id}">
                                            <option value="${c.teacher_id}">
                                                ${c.teacher_name} - ${c.teacher_major}
                                            </option>
                                        </c:if>
                                    </c:forEach>
                                </select>


                            </div>

                        </div>


                        <!-- Description -->
                        <div class="row mb-4">

                            <div class="col-md-12">

                                <label class="form-label fw-bold">
                                    Mô tả
                                </label>

                                <textarea class="form-control"
                                          rows="3"
                                          readonly>${project.description}</textarea>

                            </div>

                        </div>


                        <!-- Thành viên -->
                        <h6 class="fw-bold mb-3">
                            Danh sách thành viên
                        </h6>

                        <table class="table table-bordered">

                            <thead class="table-light">
                                <tr>
                                    <th>MSSV</th>
                                    <th>Tên sinh viên</th>
                                </tr>
                            </thead>

                            <tbody>

                                <c:forEach var="m" items="${project.member}">

                                    <tr>
                                        <td>${m.student_code}</td>
                                        <td>${m.student_name}</td>
                                    </tr>

                                </c:forEach>

                                <c:if test="${empty project.member}">
                                    <tr>
                                        <td colspan="2" class="text-center text-muted">
                                            Không có thành viên
                                        </td>
                                    </tr>
                                </c:if>

                            </tbody>

                        </table>


                        <!-- Điểm -->
                        <div class="row mt-4">

                            <div class="col-md-3">

                                <label class="form-label fw-bold">
                                    Điểm
                                </label>

                                <input type="text"
                                       class="form-control"
                                       name="score"
                                       value="${project.score}">

                            </div>

                        </div>


                        <!-- Buttons -->
                        <div class="mt-4 text-end">

                            <a href="manageProject" class="btn btn-secondary me-2">
                                <i class="bi bi-arrow-left"></i>
                                Quay lại
                            </a>

                            <button type="submit" class="btn btn-danger">
                                <i class="bi bi-save"></i>
                                Lưu thay đổi
                            </button>

                        </div>

                    </form>

                </div>

            </div>

        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

    </body>
</html>