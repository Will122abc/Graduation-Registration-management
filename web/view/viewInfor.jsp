<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Thông tin tài khoản - Xem chi tiết</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">
        <link rel="stylesheet" href="css/viewInfor.css">
    </head>
    <body>
        <jsp:include page="headeradmin.jsp" />
        <div class="container my-5">
            <div class="card view-card">
                <div class="card-body p-4">
                    <h4 class="view-title">
                        <i class="bi bi-person-circle text-danger me-2"></i>
                        Thông tin tài khoản
                    </h4>

                    <!-- Username -->
                    <div class="mb-3">
                        <label class="view-label">UserName</label>
                        <div class="view-field">${fullinfor.username}</div>
                    </div>

                    <!-- Full Name -->
                    <div class="mb-4">
                        <label class="view-label">Họ và tên</label>
                        <div class="view-field">${fullinfor.full_name}</div>
                    </div>

                    <!-- Contact Info -->
                    <h6 class="section-title">Thông tin liên hệ</h6>
                    <div class="row">
                        <div class="col-md-6 mb-3">
                            <label class="view-label">Số điện thoại</label>
                            <div class="view-field">${fullinfor.phone}</div>
                        </div>
                        <div class="col-md-6 mb-3">
                            <label class="view-label">Email</label>
                            <div class="view-field">${fullinfor.email}</div>
                        </div>
                    </div>

                    <!-- Thông tin theo Role -->
                    <c:choose>

                        <c:when test="${fullinfor.role_name == 'Student'}">
                            <h6 class="section-title">Thông tin học tập</h6>
                            <div class="row">
                                <div class="col-md-6 mb-3">
                                    <label class="view-label">Mã sinh viên</label>
                                    <div class="view-field">${fullinfor.code}</div>
                                </div>
                                <div class="col-md-6 mb-3">
                                    <label class="view-label">Chuyên ngành</label>
                                    <div class="view-field">${fullinfor.major}</div>
                                </div>
                            </div>
                            <div class="row">
                                <div class="col-md-6 mb-3">
                                    <label class="view-label">Campus</label>
                                    <div class="view-field">${fullinfor.campus}</div>
                                </div>
                            </div>
                        </c:when>

                        <c:when test="${fullinfor.role_name == 'Teacher'}">
                            <h6 class="section-title">Thông tin giảng viên</h6>
                            <div class="row">
                                <div class="col-md-6 mb-3">
                                    <label class="view-label">Mã giảng viên</label>
                                    <div class="view-field">${fullinfor.code}</div>
                                </div>
                                <div class="col-md-6 mb-3">
                                    <label class="view-label">Chuyên ngành</label>
                                    <div class="view-field">${fullinfor.major}</div>
                                </div>
                            </div>
                            <div class="row">
                                <div class="col-md-6 mb-3">
                                    <label class="view-label">Campus</label>
                                    <div class="view-field">${fullinfor.campus}</div>
                                </div>
                                <div class="col-md-6 mb-3">
                                    <label class="view-label">Mô tả</label>
                                    <div class="view-field">${fullinfor.description}</div>
                                </div>
                            </div>
                        </c:when>

                    </c:choose>

                  
                    <div class="row">
                        <div class="col-md-6 mb-3">
                            <label class="view-label">Mật khẩu</label>
                            <div class="view-field password-box">${fullinfor.password}</div>
                        </div>
                        <c:if test="${fullinfor.role_name == 'Teacher'}">
                            <div class="col-md-6 mb-3">
                                <label class="view-label">Số đồ án được tham gia</label>
                                <div class="view-field">${fullinfor.max_project}</div>
                            </div>
                        </c:if>
                    </div>

                    <!-- Role -->
                    <h6 class="section-title">Quyền hệ thống</h6>
                    <div class="mb-3">
                        <label class="view-label">Role</label>
                        <div class="view-field role-box">
                            <span class="badge border
                                  ${fullinfor.role_name == 'Admin'   ? 'bg-danger-subtle  text-danger  border-danger'  :
                                    fullinfor.role_name == 'Teacher' ? 'bg-success-subtle text-success border-success' :
                                    'bg-info-subtle    text-info    border-info'}">
                                      ${fullinfor.role_name}
                                  </span>
                            </div>
                        </div>

                        <!-- Back Button -->
                        <div class="text-end mt-4">
                            <a href="admin?tab=accounts" class="btn-back">
                                <i class="bi bi-arrow-left me-1"></i> Back
                            </a>
                        </div>

                    </div>
                </div>
            </div>
            <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
        </body>
    </html>
