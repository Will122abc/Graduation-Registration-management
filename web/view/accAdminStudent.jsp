<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Tạo tài khoản</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admincreate.css">
    </head>

    <body>

        <!-- ===== NAVBAR ===== -->
        <nav class="navbar navbar-expand-lg navbar-light navbar-custom shadow-sm">
            <div class="container-fluid px-4">
                <a class="navbar-brand d-flex align-items-center gap-3" href="home">
                    <img class="logo-img"
                         src="https://diendantructuyen.com/wp-content/uploads/2025/06/logo-truong-dai-hoc-fpt-vector-2.jpg"
                         alt="FPT Logo">
                    <span class="system-title text-uppercase">HỆ THỐNG QUẢN TRỊ</span>
                </a>
                <div class="ms-auto dropdown">
                    <button class="btn btn-user-admin dropdown-toggle" type="button" data-bs-toggle="dropdown">
                        <i class="bi bi-person-circle me-2 text-danger"></i>
                        ${sessionScope.account.username}
                    </button>
                    <ul class="dropdown-menu dropdown-menu-end shadow border-0">
                        <li>
                            <a class="dropdown-item text-danger fw-bold" href="logout">
                                <i class="bi bi-box-arrow-right me-2"></i> Đăng xuất
                            </a>
                        </li>
                    </ul>
                </div>
            </div>
        </nav>

        <!-- ===== MAIN CONTENT ===== -->
        <div class="container py-5">
            <div class="row justify-content-center">
                <div class="col-lg-9">
                    <div class="card shadow-sm main-card">
                        <div class="card-body p-5">

                            <div class="section-title">
                                <i class="bi bi-person-plus-fill text-danger me-2"></i>
                                TẠO TÀI KHOẢN MỚI
                            </div>

                            <!--  Thông báo lỗi -->
                            <c:if test="${not empty error}">
                                <div class="alert alert-danger fw-bold">
                                    <i class="bi bi-exclamation-triangle-fill me-2"></i>
                                    ${error}
                                </div>
                            </c:if>

                            <form action="CreateAccount" method="post">

                                <!-- 1. LOGIN -->
                                <div class="form-section">1. Tài khoản đăng nhập</div>
                                <div class="row g-3 mb-4">
                                    <div class="col-md-6">
                                        <label class="form-label">Tên đăng nhập *</label>
                                        <!-- ✅ Bỏ ${not empty errorr}, dùng is-invalid khi có error chung -->
                                        <input type="text" name="username" class="form-control"
                                               value="${param.username}" required>
                                    </div>
                                    <div class="col-md-6">
                                        <label class="form-label">Mật khẩu *</label>
                                        <input type="password" name="password" class="form-control"
                                               value="${param.password}" required>
                                    </div>
                                </div>

                                <!-- 2. INFO -->
                                <div class="form-section">2. Thông tin cá nhân</div>
                                <div class="row g-3 mb-4">
                                    <div class="col-12">
                                        <label class="form-label">Họ và tên *</label>
                                        <input type="text" name="full_name" class="form-control"
                                               value="${param.full_name}" required>
                                    </div>
                                    <div class="col-md-6">
                                        <label class="form-label">Số điện thoại</label>
                                        <input type="text" name="phone" class="form-control"
                                               value="${param.phone}">
                                    </div>
                                    <div class="col-md-6">
                                        <label class="form-label">Email</label>
                                        <input type="email" name="email" class="form-control"
                                               value="${param.email}">
                                    </div>
                                </div>

                                <!-- 3. ROLE -->
                                <div class="form-section">3. Phân quyền &amp; định danh</div>
                                <div class="row g-3 mb-4">
                                    <div class="col-md-6">
                                        <label class="form-label">Mã sinh viên *</label>
                                        <input type="text" name="code" class="form-control"
                                               value="${param.code}" required>
                                    </div>

                                     ${major == m.majorID} 
                                    <div class="col-md-6">
                                        <label class="form-label">Chuyên ngành *</label>
                                        <select name="major_id" class="form-select" required>
                                            <option value="" disabled ${empty major ? 'selected' : ''}>-- Chọn chuyên ngành --</option>
                                            <c:forEach var="m" items="${listMajor}">
                                                <option value="${m.majorID}" ${major == m.majorID ? 'selected' : ''}>
                                                    ${m.major_name}
                                                </option>
                                            </c:forEach>
                                        </select>
                                    </div>

                                    <!--  Cơ sở -->
                                    <div class="col-md-6">
                                        <label class="form-label">Cơ sở *</label>
                                        <select name="campus_id" class="form-select" required>
                                            <option value="" disabled ${empty campus ? 'selected' : ''}>-- Chọn cơ sở --</option>
                                            <c:forEach var="c" items="${listCampus}">
                                                <option value="${c.campusID}" ${campus == c.campusID ? 'selected' : ''}>
                                                    ${c.campus_name}
                                                </option>
                                            </c:forEach>
                                        </select>
                                    </div>

                                    <div class="col-md-6">
                                        <label class="form-label text-danger">Quyền hạn</label>
                                        <input type="text" class="form-control border-danger" value="STUDENT" readonly>
                                    </div>
                                </div>

                                <div class="d-flex justify-content-between pt-3 border-top">
                                    <a href="admin" class="btn btn-outline-secondary px-4">
                                        <i class="bi bi-arrow-left"></i> Quay lại
                                    </a>
                                    <button type="submit" class="btn btn-danger px-5 fw-bold">
                                        XÁC NHẬN TẠO TÀI KHOẢN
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
