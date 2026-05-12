<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Cập nhật tài khoản</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">
        <link rel="stylesheet" href="css/update.css">
    </head>
    <body>
        <jsp:include page="headeradmin.jsp" />
        <div class="container my-5">
            <div class="card shadow-sm border-0 rounded-4">
                <div class="card-body p-4">

                    <h4 class="fw-bold mb-4">
                        <i class="bi bi-person-circle text-danger me-2"></i>
                        Cập nhật tài khoản
                    </h4>

                    <c:if test="${not empty error}">
                        <div class="alert alert-danger fw-bold">
                            <i class="bi bi-exclamation-triangle-fill me-2"></i>
                            ${error}
                        </div>
                    </c:if>

                    <form action="update" method="post">
                        <input type="hidden" name="account_id" value="${accupdate.accountId}">
                        <input type="hidden" name="role_id"    value="${accupdate.roleId}">

                        <div class="mb-3">
                            <label class="form-label fw-semibold">UserName</label>
                            <input type="text" class="form-control bg-light"
                                   value="${accupdate.username}" readonly>
                        </div>

                        <!-- ===== STUDENT FIELDS ===== -->
                        <c:if test="${accupdate.roleId == 1}">

                            <div class="mb-3">
                                <label class="form-label fw-semibold">Họ và tên</label>
                                <c:if test="${not empty param.full_name}">
                                    <input type="text" name="full_name" class="form-control"
                                           value="${param.full_name}" required>
                                </c:if>
                                <c:if test="${empty param.full_name}">
                                    <input type="text" name="full_name" class="form-control"
                                           value="${stuupdate.fullName}" required>
                                </c:if>
                            </div>

                            <h6 class="fw-bold mt-4 mb-3">Thông tin liên hệ</h6>
                            <div class="row">
                                <div class="col-md-6 mb-3">
                                    <label class="form-label">Số điện thoại</label>
                                    <c:if test="${not empty param.phone}">
                                        <input type="text" name="phone" class="form-control"
                                               value="${param.phone}">
                                    </c:if>
                                    <c:if test="${empty param.phone}">
                                        <input type="text" name="phone" class="form-control"
                                               value="${stuupdate.phone}">
                                    </c:if>
                                </div>
                                <div class="col-md-6 mb-3">
                                    <label class="form-label">Email</label>
                                    <c:if test="${not empty param.email}">
                                        <input type="email" name="email" class="form-control"
                                               value="${param.email}">
                                    </c:if>
                                    <c:if test="${empty param.email}">
                                        <input type="email" name="email" class="form-control"
                                               value="${stuupdate.email}">
                                    </c:if>
                                </div>
                            </div>

                            <h6 class="fw-bold mt-4 mb-3">Thông tin học tập</h6>
                            <div class="mb-3">
                                <label class="form-label">Mã sinh viên</label>
                                <c:if test="${not empty param.code}">
                                    <input type="text" name="code" class="form-control"
                                           value="${param.code}">
                                </c:if>
                                <c:if test="${empty param.code}">
                                    <input type="text" name="code" class="form-control"
                                           value="${stuupdate.studentCode}">
                                </c:if>
                            </div>

                    
                            <h6 class="fw-bold mt-4 mb-3">Đổi mật khẩu (tùy chọn)</h6>
                            <div class="mb-3">
                                <input type="text" name="newPassword" class="form-control"
                                       value="${stuupdate.password}"
                                       placeholder="Để trống nếu không muốn đổi">
                            </div>

                        </c:if>

                        <!-- ===== TEACHER FIELDS ===== -->
                        <c:if test="${accupdate.roleId == 2}">

                            <div class="mb-3">
                                <label class="form-label fw-semibold">Họ và tên</label>
                                <c:if test="${not empty param.full_name}">
                                    <input type="text" name="full_name" class="form-control"
                                           value="${param.full_name}" required>
                                </c:if>
                                <c:if test="${empty param.full_name}">
                                    <input type="text" name="full_name" class="form-control"
                                           value="${teaupdate.fullName}" required>
                                </c:if>
                            </div>

                            <h6 class="fw-bold mt-4 mb-3">Thông tin liên hệ</h6>
                            <div class="row">
                                <div class="col-md-6 mb-3">
                                    <label class="form-label">Số điện thoại</label>
                                    <c:if test="${not empty param.phone}">
                                        <input type="text" name="phone" class="form-control"
                                               value="${param.phone}">
                                    </c:if>
                                    <c:if test="${empty param.phone}">
                                        <input type="text" name="phone" class="form-control"
                                               value="${teaupdate.phone}">
                                    </c:if>
                                </div>
                                <div class="col-md-6 mb-3">
                                    <label class="form-label">Email</label>
                                    <c:if test="${not empty param.email}">
                                        <input type="email" name="email" class="form-control"
                                               value="${param.email}">
                                    </c:if>
                                    <c:if test="${empty param.email}">
                                        <input type="email" name="email" class="form-control"
                                               value="${teaupdate.email}">
                                    </c:if>
                                </div>
                            </div>

                            <h6 class="fw-bold mt-4 mb-3">Thông tin giảng viên</h6>
                            <div class="mb-3">
                                <label class="form-label">Mã giảng viên</label>
                                <c:if test="${not empty param.code}">
                                    <input type="text" name="code" class="form-control"
                                           value="${param.code}">
                                </c:if>
                                <c:if test="${empty param.code}">
                                    <input type="text" name="code" class="form-control"
                                           value="${teaupdate.teacherCode}">
                                </c:if>
                            </div>

                            <div class="mb-3">
                                <label class="form-label">Mô tả</label>
                                <c:if test="${not empty param.description}">
                                    <textarea name="description" class="form-control" rows="3">${param.description}</textarea>
                                </c:if>
                                <c:if test="${empty param.description}">
                                    <textarea name="description" class="form-control" rows="3">${teaupdate.description}</textarea>
                                </c:if>
                            </div>

                            <!--  Số lượng project  -->
                            <div class="mb-3">
                                <label class="form-label">Số lượng project được nhận</label>
                                <c:if test="${not empty param.max_projects}">
                                    <input type="number" name="max_projects" class="form-control"
                                           value="${param.max_projects}">
                                </c:if>
                                <c:if test="${empty param.max_projects}">
                                    <input type="number" name="max_projects" class="form-control"
                                           value="${teaupdate.max_project}">
                                </c:if>
                            </div>

                            <!-- Mật khẩu Teacher -->
                            <h6 class="fw-bold mt-4 mb-3">Đổi mật khẩu (tùy chọn)</h6>
                            <div class="mb-3">
                                <input type="text" name="newPassword" class="form-control"
                                       value="${teaupdate.password}"
                                       placeholder="Để trống nếu không muốn đổi">
                            </div>

                        </c:if>

                        <!-- Quyền hạn (readonly) -->
                        <h6 class="fw-bold mt-4 mb-3">Quyền hạn hệ thống</h6>
                        <div class="mb-3">
                            <span class="badge border fs-6
                                  ${accupdate.roleId == 3 ? 'bg-danger-subtle  text-danger  border-danger'  :
                                    accupdate.roleId == 2 ? 'bg-success-subtle text-success border-success' :
                                    'bg-info-subtle    text-info    border-info'}">
                                  <c:forEach var="a" items="${listrole}">
                                      <c:if test="${a.roleId == accupdate.roleId}">${a.roleName}</c:if>
                                  </c:forEach>
                            </span>
                        </div>

                        <div class="text-end mt-4">
                            <a href="admin" class="btn btn-secondary px-4">
                                <i class="bi bi-arrow-left me-1"></i> Back
                            </a>
                            <button type="submit" class="btn btn-danger px-4">
                                Cập nhật thông tin
                            </button>
                        </div>

                    </form>
                </div>
            </div>
        </div>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>