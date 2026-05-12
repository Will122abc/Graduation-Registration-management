<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <title>Sửa kỳ đăng ký</title>
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">
    </head>
    <body>
        <jsp:include page="headeradmin.jsp" />
        <div class="container my-4">
            <div class="row justify-content-center">
                <div class="col-md-6">
                    <div class="card shadow-sm">
                        <div class="card-header bg-danger text-white fw-bold">
                            <i class="bi bi-calendar-range me-2"></i>Sửa kỳ đăng ký
                        </div>
                        <div class="card-body">

                            <%-- ✅ Thông báo thành công --%>
                            <c:if test="${not empty success}">
                                <div class="alert alert-success alert-dismissible fade show" role="alert">
                                    <i class="bi bi-check-circle-fill me-2"></i>${success}
                                    <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                                </div>
                            </c:if>

                            <%-- Thông báo lỗi --%>
                            <c:if test="${not empty error}">
                                <div class="alert alert-danger alert-dismissible fade show" role="alert">
                                    <i class="bi bi-exclamation-triangle-fill me-2"></i>${error}
                                    <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                                </div>
                            </c:if>

                            <form action="editSemester" method="post">
                                <input type="hidden" name="semester_id" value="${semester.semester_id}">

                                <div class="mb-3">
                                    <label class="form-label fw-bold">Tên kỳ</label>
                                    <input type="text" name="semester_name"
                                           class="form-control"
                                           value="${semester.semester_name}"
                                           placeholder="VD: Kỳ Fall 2025" required>
                                </div>

                                <div class="row mb-3">
                                    <div class="col">
                                        <label class="form-label fw-bold">Ngày mở đăng ký</label>
                                        <input type="date" name="start_date"
                                               class="form-control"
                                               value="${semester.start_date}" required>
                                    </div>
                                    <div class="col">
                                        <label class="form-label fw-bold">Ngày đóng đăng ký</label>
                                        <input type="date" name="end_date"
                                               class="form-control"
                                               value="${semester.end_date}" required>
                                    </div>
                                </div>

                                <div class="d-flex justify-content-between mt-4">
                                    <a href="admin?tab=semester" class="btn btn-secondary">
                                        <i class="bi bi-arrow-left me-1"></i> Quay lại
                                    </a>
                                    <button type="submit" class="btn btn-danger">
                                        <i class="bi bi-save me-1"></i> Lưu thay đổi
                                    </button>
                                </div>
                            </form>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>