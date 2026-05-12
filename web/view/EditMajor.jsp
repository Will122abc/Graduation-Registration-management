<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="vi">

    <head>
        <meta charset="UTF-8">
        <title>Chỉnh sửa chuyên nghành - FPT University</title>
        <meta name="viewport" content="width=device-width, initial-scale=1.0">

        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">
    </head>

    <body>

        <div class="container-fluid container-lg my-4 px-3">

            <jsp:include page="headeradmin.jsp" />


            <!-- Centered form -->
            <div class="row justify-content-center">
                <div class="col-12 col-md-8 col-lg-6">

                    <div class="card shadow-sm p-4">

                        <div class="d-flex justify-content-between align-items-center mb-4">
                            <h5 class="fw-bold text-danger mb-0">
                                <i class="bi bi-geo-alt-fill me-2"></i>CHỈNH SỬA CHUYÊN NGHÀNH
                            </h5>

                        </div>

                        <c:if test="${not empty errorMsg}">
                            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                                <i class="bi bi-exclamation-circle-fill me-2"></i>${errorMsg}
                                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                            </div>
                        </c:if>

                        <c:if test="${not empty successMsg}">
                            <div class="alert alert-success alert-dismissible fade show" role="alert">
                                <i class="bi bi-check-circle-fill me-2"></i>${successMsg}
                                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                            </div>
                        </c:if>

                        <form action="editMajor" method="post">

                            <input type="hidden" name="major_id" value="${major.majorID}">

                            <div class="mb-3">
                                <label class="form-label fw-semibold">
                                    Tên cơ sở <span class="text-danger"></span>
                                </label>

                                <c:if test="${not empty major_name}">
                                    <input type="text" name="major_name" class="form-control"
                                           value="${major_name}" placeholder="VD: Kỹ thuật phần mềm" required>
                                </c:if>

                                <c:if test="${empty major_name}">
                                    <input type="text" name="major_name" class="form-control"
                                           value="${major.major_name}" placeholder="VD: Kỹ thuật phần mềm" required>
                                </c:if>
                            </div>

                            <div class="d-flex gap-2 mt-4">
                                <button type="submit" class="btn btn-danger">
                                    <i class="bi bi-save me-1"></i>Lưu thay đổi
                                </button>
                                <a href="admin?tab=campus_major" class="btn btn-outline-secondary">Hủy</a>
                            </div>

                        </form>
                        <p style="color: red">${error}</p>

                    </div>

                </div>
            </div>

        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

    </body>
</html>
