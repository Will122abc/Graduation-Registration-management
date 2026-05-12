<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Thông tin tài khoản</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">
        <link rel="stylesheet" href="css/infor.css">
    </head>
    <body>

        <jsp:include page="header.jsp"/>

        <div class="container my-5">
            <div class="card shadow-sm border-0 rounded-4">
                <div class="card-body p-4">

                    <h4 class="fw-bold mb-4">
                        <i class="bi bi-person-circle text-danger me-2"></i>
                        Thông tin tài khoản
                    </h4>

                    <c:if test="${not empty error}">
                        <div class="alert alert-danger fw-bold">
                            <i class="bi bi-exclamation-triangle-fill me-2"></i>
                            ${error}
                        </div>
                    </c:if>

                    <form action="infor" method="post">

                      
                        <div class="mb-3">
                            <label class="form-label fw-semibold">Mã số sinh viên</label>
                            <input type="text" name="student_id"
                                   class="form-control bg-light"
                                   value="${inforstu.studentCode}"
                                   readonly>
                        </div>

                        
                        <div class="mb-4">
                            <label class="form-label fw-semibold">Họ và tên</label>
                            <c:if test="${not empty param.full_name}">
                                <input type="text" name="full_name"
                                       class="form-control"
                                       value="${param.full_name}" required>
                            </c:if>
                            <c:if test="${empty param.full_name}">
                                <input type="text" name="full_name"
                                       class="form-control"
                                       value="${inforstu.fullName}" required>
                            </c:if>
                        </div>

                        
                        <h6 class="fw-bold mt-4 mb-3">Thông tin liên hệ</h6>
                        <div class="row">
                            <div class="col-md-6 mb-3">
                                <label class="form-label">Số điện thoại</label>
                                <c:if test="${not empty param.phone}">
                                    <input type="text" name="phone"
                                           class="form-control"  required
                                           value="${param.phone}">
                                </c:if>
                                <c:if test="${empty param.phone}">
                                    <input type="text" name="phone"
                                           class="form-control"
                                           value="${inforstu.phone}" required>
                                </c:if>
                            </div>
                            <div class="col-md-6 mb-3">
                                <label class="form-label">Email</label>
                                <c:if test="${not empty param.email}">
                                    <input type="email" name="email"
                                           class="form-control" required
                                           value="${param.email}">
                                </c:if>
                                <c:if test="${empty param.email}">
                                    <input type="email" name="email"
                                           class="form-control"
                                           value="${inforstu.email}" required>
                                </c:if>
                            </div>
                        </div>

                       
                        <h6 class="fw-bold mt-4 mb-3">Thông tin đăng nhập</h6>
                        <div class="mb-3">
                            <label class="form-label">Tên đăng nhập</label>
                            <input type="text" name="username"
                                   class="form-control bg-light"
                                   value="${inforacc.username}"
                                   readonly>
                        </div>

                        
                        
                        <h6 class="fw-bold mt-4 mb-3">Đổi mật khẩu (tùy chọn)</h6>
                            <div class="mb-3">
                                <input type="text" name="newPassword" class="form-control"
                                       value="${inforstu.password}"
                                       placeholder="Để trống nếu không muốn đổi">
                            </div>

                        <div class="text-end mt-4">
                            <button type="submit" class="btn btn-danger px-4">
                                Cập nhật thông tin
                            </button>
                        </div>

                    </form>

                </div>
            </div>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
        <script>
            var params = new URLSearchParams(window.location.search);
            if (params.get('success') === 'true') {
                alert('Cập nhật thông tin thành công!');
            }
        </script>
        <jsp:include page="footer.jsp" />
    </body>
</html>