<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="vi">

    <head>
        <meta charset="UTF-8">
        <title>Admin - FPT University</title>
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">
    </head>

    <body>

        <div class="container my-4">

            <jsp:include page="headeradmin.jsp" />

            <ul class="nav nav-tabs mb-4">
                <li class="nav-item">
                    <a class="nav-link ${tab == 'projects' || empty tab ? 'active' : ''} fw-bold"
                       href="admin?tab=projects">
                        <i class="bi bi-journal-check me-2"></i>Đơn đăng ký đồ án
                    </a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${tab == 'accounts' ? 'active' : ''} fw-bold"
                       href="admin?tab=accounts">
                        <i class="bi bi-people me-2"></i>Quản lý tài khoản
                    </a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${tab == 'semester' ? 'active' : ''} fw-bold"
                       href="admin?tab=semester">
                        <i class="bi bi-calendar-range me-2"></i>Kỳ đăng ký
                    </a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${tab == 'campus_major' ? 'active' : ''} fw-bold"
                       href="admin?tab=campus_major">
                        <i class="bi bi-building me-2"></i>Cơ sở &amp; Chuyên ngành
                    </a>
                </li>
            </ul>

            <div class="tab-content">

                <!-- ================= PROJECT TAB ================= -->
                <c:if test="${tab == 'projects' || empty tab}">
                    <div class="card shadow-sm p-4">
                        <div class="d-flex justify-content-between align-items-center mb-3">
                            <h5 class="fw-bold text-danger mb-0">DANH SÁCH ĐỒ ÁN</h5>
                            <div class="d-flex gap-2">
                                <form action="admin" method="get" class="d-flex">
                                    <input type="hidden" name="tab" value="projects">
                                    <input type="text" name="keyword" value="${keyword}"
                                           class="form-control form-control-sm"
                                           placeholder="Tìm sinh viên / đề tài">
                                    <button class="btn btn-outline-primary btn-sm ms-2">
                                        <i class="bi bi-search"></i>
                                    </button>
                                </form>
                                <a href="manageProject" class="btn btn-danger btn-sm">Quản lý đồ án</a>
                            </div>
                        </div>

                        <table class="table table-bordered table-hover align-middle">
                            <thead class="table-light">
                                <tr>
                                    <th>MSSV</th>
                                    <th>Sinh viên</th>
                                    <th>Đề tài</th>
                                    <th class="text-center">Trạng thái</th>
                                    <th>Thời gian</th>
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
                                                    <span class="badge bg-warning-subtle text-warning border border-warning">Chờ duyệt</span>
                                                </c:when>
                                                <c:when test="${a.status == 1}">
                                                    <span class="badge bg-success-subtle text-success border border-success">Đã duyệt</span>
                                                </c:when>
                                                <c:when test="${a.status == 2}">
                                                    <span class="badge bg-danger-subtle text-danger border border-danger">Từ chối</span>
                                                    <c:if test="${not empty a.reject_reason}">
                                                        <br>
                                                        <small class="text-danger fst-italic">
                                                            <i class="bi bi-chat-left-text me-1"></i>${a.reject_reason}
                                                        </small>
                                                    </c:if>
                                                </c:when>
                                            </c:choose>
                                        </td>
                                        <td>${a.time}</td>
                                        <td class="text-center">
                                            <a href="viewProject?id=${a.request_id}"
                                               class="btn btn-sm btn-outline-primary me-1" title="Xem chi tiết">
                                                <i class="bi bi-eye"></i>
                                            </a>
                                            <c:if test="${a.status == 0}">
                                                <a href="approveProject?id=${a.request_id}"
                                                   class="btn btn-sm btn-outline-success me-1" title="Duyệt">
                                                    <i class="bi bi-check-circle"></i>
                                                </a>
                                                <a href="rejectProject?id=${a.request_id}"
                                                   class="btn btn-sm btn-outline-danger me-1"
                                                   title="Từ chối"
                                                   onclick="toggleRejectForm('form-${a.request_id}'); return false;">
                                                    <i class="bi bi-x-circle"></i>
                                                </a>
                                            </c:if>
                                            <a href="deleteProjectRequest?id=${a.request_id}"
                                               class="btn btn-sm btn-outline-danger"
                                               onclick="return confirm('Bạn chắc chắn muốn xóa?')" title="Xóa">
                                                <i class="bi bi-trash"></i>
                                            </a>
                                        </td>
                                    </tr>
                                    <tr id="form-${a.request_id}" style="display:none;">
                                        <td colspan="6" class="bg-danger-subtle">
                                            <form action="rejectProject" method="post"
                                                  class="d-flex align-items-center gap-2 p-1">
                                                <input type="hidden" name="request_id" value="${a.request_id}">
                                                <i class="bi bi-chat-left-text text-danger fs-5"></i>
                                                <input type="text"
                                                       name="reject_reason"
                                                       class="form-control form-control-sm"
                                                       placeholder="Nhập lý do từ chối..."
                                                       required>
                                                <button type="submit" class="btn btn-danger btn-sm text-nowrap">
                                                    <i class="bi bi-x-circle me-1"></i>Xác nhận
                                                </button>
                                                <button type="button"
                                                        class="btn btn-secondary btn-sm text-nowrap"
                                                        onclick="toggleRejectForm('form-${a.request_id}')">
                                                    Hủy
                                                </button>
                                            </form>
                                        </td>
                                    </tr>
                                </c:forEach>
                                <c:if test="${empty listProject}">
                                    <tr><td colspan="6" class="text-center text-muted">Không có dữ liệu.</td></tr>
                                </c:if>
                            </tbody>
                        </table>
                        <nav class="mt-3">
                            <ul class="pagination justify-content-center">
                                <c:if test="${currentPageProject > 1}">
                                    <li class="page-item">
                                        <a class="page-link" href="admin?tab=projects&pageProject=${currentPageProject-1}">Previous</a>
                                    </li>
                                </c:if>
                                <c:forEach begin="1" end="${totalPageProject}" var="i">
                                    <li class="page-item ${i == currentPageProject ? 'active' : ''}">
                                        <a class="page-link" href="admin?tab=projects&pageProject=${i}">${i}</a>
                                    </li>
                                </c:forEach>
                                <c:if test="${currentPageProject < totalPageProject}">
                                    <li class="page-item">
                                        <a class="page-link" href="admin?tab=projects&pageProject=${currentPageProject+1}">Next</a>
                                    </li>
                                </c:if>
                            </ul>
                        </nav>
                    </div>
                </c:if>

                <!-- ================= ACCOUNT TAB ================= -->
                <c:if test="${tab == 'accounts'}">
                    <div class="card shadow-sm p-4">
                        <div class="d-flex justify-content-between mb-3">
                            <h5 class="fw-bold text-danger">DANH SÁCH TÀI KHOẢN</h5>
                            <form action="admin" method="get" class="d-flex">
                                <input type="hidden" name="tab" value="accounts">
                                <input type="text" name="keyword_account" value="${keyword_account}"
                                       class="form-control form-control-sm" placeholder="Tìm sinh viên">
                                <button class="btn btn-outline-primary btn-sm ms-2">
                                    <i class="bi bi-search"></i>
                                </button>
                            </form>
                            <div class="dropdown">
                                <button class="btn btn-dark btn-sm dropdown-toggle" data-bs-toggle="dropdown">Tạo User</button>
                                <ul class="dropdown-menu dropdown-menu-end shadow-sm">
                                    <li><a class="dropdown-item" href="CreateAccount"><i class="bi bi-person text-primary me-2"></i>Student</a></li>
                                    <li><a class="dropdown-item" href="CreateTeacher"><i class="bi bi-person-badge text-success me-2"></i>Teacher</a></li>
                                </ul>
                            </div>
                        </div>
                        <table class="table table-bordered table-hover align-middle">
                            <thead class="table-light">
                                <tr>
                                    <th>Username</th>
                                    <th>Password</th>
                                    <th>Role</th>
                                    <th class="text-center">Thao tác</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="acc" items="${listA}">
                                    <tr>
                                        <td><strong>${acc.getAccountName()}</strong></td>
                                        <td>${acc.getPassword()}</td>
                                        <td>
                                            <span class="badge border
                                                  ${acc.roleName == 'Admin'   ? 'bg-danger-subtle text-danger border-danger' :
                                                    acc.roleName == 'Teacher' ? 'bg-success-subtle text-success border-success' :
                                                    acc.roleName == 'Student' ? 'bg-info-subtle text-info border-info' : 'bg-secondary'}">
                                                      ${acc.getRoleName()}
                                                  </span>
                                            </td>
                                            <td class="text-center">
                                                <a href="view?id=${acc.accountId}" class="btn btn-sm btn-outline-primary me-1"><i class="bi bi-eye"></i></a>
                                                <a href="update?id=${acc.accountId}" class="btn btn-sm btn-outline-secondary me-1"><i class="bi bi-pencil-square"></i></a>
                                                <a href="delete?id=${acc.accountId}" class="btn btn-sm btn-outline-danger"
                                                   onclick="return confirm('Bạn chắc chắn muốn xóa?')"><i class="bi bi-trash"></i></a>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                    <c:if test="${empty listA}">
                                        <tr><td colspan="4" class="text-center text-muted">Chưa có tài khoản.</td></tr>
                                    </c:if>
                                </tbody>
                            </table>
                            <nav class="mt-3">
                                <ul class="pagination justify-content-center">
                                    <c:if test="${currentPage > 1}">
                                        <li class="page-item">
                                            <a class="page-link" href="admin?tab=accounts&page=${currentPage-1}">Previous</a>
                                        </li>
                                    </c:if>
                                    <c:forEach begin="1" end="${totalPage}" var="i">
                                        <li class="page-item ${i == currentPage ? 'active' : ''}">
                                            <a class="page-link" href="admin?tab=accounts&page=${i}">${i}</a>
                                        </li>
                                    </c:forEach>
                                    <c:if test="${currentPage < totalPage}">
                                        <li class="page-item">
                                            <a class="page-link" href="admin?tab=accounts&page=${currentPage+1}">Next</a>
                                        </li>
                                    </c:if>
                                </ul>
                            </nav>
                        </div>
                    </c:if>

                    <!-- ================= SEMESTER TAB ================= -->
                    <c:if test="${tab == 'semester'}">
                        <div class="card shadow-sm p-4">
                            <div class="d-flex justify-content-between align-items-center mb-3">
                                <h5 class="fw-bold text-danger mb-0">
                                    <i class="bi bi-calendar-range me-2"></i>QUẢN LÝ KỲ ĐĂNG KÝ
                                </h5>
                                <button class="btn btn-danger btn-sm"
                                        data-bs-toggle="modal" data-bs-target="#modalAddSemester">
                                    <i class="bi bi-plus-circle me-1"></i> Thêm kỳ
                                </button>
                            </div>
                            <table class="table table-bordered table-hover align-middle">
                                <thead class="table-light">
                                    <tr>
                                        <th>STT</th>
                                        <th>Tên kỳ</th>
                                        <th class="text-center">Ngày mở đăng ký</th>
                                        <th class="text-center">Ngày đóng đăng ký</th>
                                        <th class="text-center">Thao tác</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="s" items="${listSemester}" varStatus="loop">
                                        <tr>
                                            <td>${loop.index + 1}</td>
                                            <td><strong>${s.semester_name}</strong></td>
                                            <td class="text-center">
                                                <span class="badge bg-success-subtle text-success border border-success">
                                                    <i class="bi bi-calendar-check me-1"></i>${s.start_date}
                                                </span>
                                            </td>
                                            <td class="text-center">
                                                <span class="badge bg-danger-subtle text-danger border border-danger">
                                                    <i class="bi bi-calendar-x me-1"></i>${s.end_date}
                                                </span>
                                            </td>
                                            <td class="text-center">
                                                <a href="editSemester?id=${s.semester_id}"
                                                   class="btn btn-sm btn-outline-secondary me-1" title="Sửa">
                                                    <i class="bi bi-pencil-square"></i>
                                                </a>
                                                <a href="deleteSemester?id=${s.semester_id}"
                                                   class="btn btn-sm btn-outline-danger"
                                                   onclick="return confirm('Xác nhận xóa kỳ này?')" title="Xóa">
                                                    <i class="bi bi-trash"></i>
                                                </a>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                    <c:if test="${empty listSemester}">
                                        <tr><td colspan="5" class="text-center text-muted">Chưa có kỳ đăng ký nào.</td></tr>
                                    </c:if>
                                </tbody>
                            </table>
                            <nav class="mt-3">
                                <ul class="pagination justify-content-center">
                                    <c:if test="${currentPageSemester > 1}">
                                        <li class="page-item">
                                            <a class="page-link" href="admin?tab=semester&pageSemester=${currentPageSemester-1}">Previous</a>
                                        </li>
                                    </c:if>
                                    <c:forEach begin="1" end="${totalPageSemester}" var="i">
                                        <li class="page-item ${i == currentPageSemester ? 'active' : ''}">
                                            <a class="page-link" href="admin?tab=semester&pageSemester=${i}">${i}</a>
                                        </li>
                                    </c:forEach>
                                    <c:if test="${currentPageSemester < totalPageSemester}">
                                        <li class="page-item">
                                            <a class="page-link" href="admin?tab=semester&pageSemester=${currentPageSemester+1}">Next</a>
                                        </li>
                                    </c:if>
                                </ul>
                            </nav>
                        </div>
                    </c:if>

                    <!-- ================= CAMPUS & MAJOR TAB ================= -->
                    <c:if test="${tab == 'campus_major'}">
                        <div class="row g-4">

                            <!-- ---- CƠ SỞ ---- -->
                            <div class="col-md-5">
                                <div class="card shadow-sm p-4 h-100">
                                    <div class="d-flex justify-content-between align-items-center mb-3">
                                        <h5 class="fw-bold text-danger mb-0">
                                            <i class="bi bi-building me-2"></i>DANH SÁCH CƠ SỞ
                                        </h5>
                                        <button class="btn btn-danger btn-sm"
                                                data-bs-toggle="modal" data-bs-target="#modalAddCampus">
                                            <i class="bi bi-plus-circle me-1"></i> Thêm cơ sở
                                        </button>
                                    </div>

                                    <table class="table table-bordered table-hover align-middle">
                                        <thead class="table-light">
                                            <tr>
                                                <th>#</th>
                                                <th>Tên cơ sở</th>
                                                <th class="text-center">Thao tác</th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <c:forEach var="campus" items="${listCampus}" varStatus="loop">
                                                <tr>
                                                    <td>${loop.index + 1}</td>
                                                    <td><strong>${campus.campus_name}</strong></td>
                                                    <td class="text-center">
                                                        <a href="editCampus?id=${campus.campusID}"
                                                           class="btn btn-sm btn-outline-secondary me-1" title="Sửa">
                                                            <i class="bi bi-pencil-square"></i>
                                                        </a>
                                                        <a href="deleteCampus?id=${campus.campusID}"
                                                           class="btn btn-sm btn-outline-danger"
                                                           onclick="return confirm('Xác nhận xóa cơ sở này?')" title="Xóa">
                                                            <i class="bi bi-trash"></i>
                                                        </a>
                                                    </td>
                                                </tr>
                                            </c:forEach>
                                            <c:if test="${empty listCampus}">
                                                <tr><td colspan="3" class="text-center text-muted">Chưa có cơ sở nào.</td></tr>
                                            </c:if>
                                        </tbody>
                                    </table>

                                    <nav class="mt-2">
                                        <ul class="pagination pagination-sm justify-content-center mb-0">
                                            <c:if test="${currentPageCampus > 1}">
                                                <li class="page-item">
                                                    <a class="page-link" href="admin?tab=campus_major&pageCampus=${currentPageCampus-1}">Previous</a>
                                                </li>
                                            </c:if>
                                            <c:forEach begin="1" end="${totalPageCampus}" var="i">
                                                <li class="page-item ${i == currentPageCampus ? 'active' : ''}">
                                                    <a class="page-link" href="admin?tab=campus_major&pageCampus=${i}">${i}</a>
                                                </li>
                                            </c:forEach>
                                            <c:if test="${currentPageCampus < totalPageCampus}">
                                                <li class="page-item">
                                                    <a class="page-link" href="admin?tab=campus_major&pageCampus=${currentPageCampus+1}">Next</a>
                                                </li>
                                            </c:if>
                                        </ul>
                                    </nav>
                                </div>
                            </div>

                            <!-- ---- CHUYÊN NGÀNH ---- -->
                            <div class="col-md-7">
                                <div class="card shadow-sm p-4 h-100">
                                    <div class="d-flex justify-content-between align-items-center mb-3">
                                        <h5 class="fw-bold text-danger mb-0">
                                            <i class="bi bi-mortarboard me-2"></i>DANH SÁCH CHUYÊN NGÀNH
                                        </h5>
                                        <button class="btn btn-danger btn-sm"
                                                data-bs-toggle="modal" data-bs-target="#modalAddMajor">
                                            <i class="bi bi-plus-circle me-1"></i> Thêm chuyên ngành
                                        </button>
                                    </div>

                                    <table class="table table-bordered table-hover align-middle">
                                        <thead class="table-light">
                                            <tr>
                                                <th>STT</th>
                                                <th>Tên chuyên ngành</th>
                                                <th class="text-center">Thao tác</th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <c:forEach var="major" items="${listMajor}" varStatus="loop">
                                                <tr>
                                                    <td>${loop.index + 1}</td>
                                                    <td><strong>${major.major_name}</strong></td>
                                                    <td class="text-center">
                                                        <a href="editMajor?id=${major.majorID}"
                                                           class="btn btn-sm btn-outline-secondary me-1" title="Sửa">
                                                            <i class="bi bi-pencil-square"></i>
                                                        </a>
                                                        <a href="deleteMajor?id=${major.majorID}"
                                                           class="btn btn-sm btn-outline-danger"
                                                           onclick="return confirm('Xác nhận xóa chuyên ngành này?')" title="Xóa">
                                                            <i class="bi bi-trash"></i>
                                                        </a>
                                                    </td>
                                                </tr>
                                            </c:forEach>
                                            <c:if test="${empty listMajor}">
                                                <tr><td colspan="3" class="text-center text-muted">Chưa có chuyên ngành nào.</td></tr>
                                            </c:if>
                                        </tbody>
                                    </table>

                                    <nav class="mt-2">
                                        <ul class="pagination pagination-sm justify-content-center mb-0">
                                            <c:if test="${currentPageMajor > 1}">
                                                <li class="page-item">
                                                    <a class="page-link" href="admin?tab=campus_major&pageMajor=${currentPageMajor-1}">Previous</a>
                                                </li>
                                            </c:if>
                                            <c:forEach begin="1" end="${totalPageMajor}" var="i">
                                                <li class="page-item ${i == currentPageMajor ? 'active' : ''}">
                                                    <a class="page-link" href="admin?tab=campus_major&pageMajor=${i}">${i}</a>
                                                </li>
                                            </c:forEach>
                                            <c:if test="${currentPageMajor < totalPageMajor}">
                                                <li class="page-item">
                                                    <a class="page-link" href="admin?tab=campus_major&pageMajor=${currentPageMajor+1}">Next</a>
                                                </li>
                                            </c:if>
                                        </ul>
                                    </nav>
                                </div>
                            </div>

                        </div>
                    </c:if>

                </div>
            </div>

            <!-- ================= MODAL THÊM KỲ ================= -->
            <div class="modal fade" id="modalAddSemester" tabindex="-1">
                <div class="modal-dialog">
                    <div class="modal-content">
                        <form action="addSemester" method="post">
                            <div class="modal-header">
                                <h5 class="modal-title fw-bold">
                                    <i class="bi bi-calendar-plus me-2"></i>Thêm kỳ đăng ký
                                </h5>
                                <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                            </div>
                            <div class="modal-body">
                                <div class="mb-3">
                                    <label class="form-label fw-bold">Tên kỳ <span class="text-danger">*</span></label>
                                    <input type="text" name="semester_name" class="form-control"
                                           placeholder="VD: Kỳ Fall 2025" required>
                                </div>
                               
                                <div class="mb-3">
                                    <label class="form-label fw-bold">Ngày mở đăng ký <span class="text-danger">*</span></label>
                                    <input type="date" name="start_date" class="form-control" required>
                                </div>
                                <div class="mb-3">
                                    <label class="form-label fw-bold">Ngày đóng đăng ký <span class="text-danger">*</span></label>
                                    <input type="date" name="end_date" class="form-control" required>
                                </div>
                            </div>
                            <div class="modal-footer">
                                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Hủy</button>
                                <button type="submit" class="btn btn-danger">
                                    <i class="bi bi-plus-circle me-1"></i> Thêm
                                </button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>

            <!-- ================= MODAL THÊM CƠ SỞ ================= -->
            <div class="modal fade" id="modalAddCampus" tabindex="-1">
                <div class="modal-dialog">
                    <div class="modal-content">
                        <form action="addCampus" method="post">
                            <div class="modal-header">
                                <h5 class="modal-title fw-bold">
                                    <i class="bi bi-building-add me-2"></i>Thêm cơ sở
                                </h5>
                                <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                            </div>
                            <div class="modal-body">
                                <c:if test="${not empty errorCampus}">
                                    <div class="alert alert-danger py-2">
                                        <i class="bi bi-exclamation-triangle-fill me-1"></i>${errorCampus}
                                    </div>
                                </c:if>
                                <div class="mb-3">
                                    <label class="form-label fw-bold">Tên cơ sở <span class="text-danger">*</span></label>
                                    <input type="text" name="campus_name" class="form-control"
                                           value="${campusNameInput}"
                                           placeholder="VD: FPT Hà Nội" required>
                                </div>
                            </div>
                            <div class="modal-footer">
                                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Hủy</button>
                                <button type="submit" class="btn btn-danger">
                                    <i class="bi bi-plus-circle me-1"></i> Thêm
                                </button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>

            <!-- ================= MODAL THÊM CHUYÊN NGÀNH ================= -->
            <div class="modal fade" id="modalAddMajor" tabindex="-1">
                <div class="modal-dialog">
                    <div class="modal-content">
                        <form action="addMajor" method="post">
                            <div class="modal-header">
                                <h5 class="modal-title fw-bold">
                                    <i class="bi bi-mortarboard me-2"></i>Thêm chuyên ngành
                                </h5>
                                <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                            </div>
                            <div class="modal-body">
                                <c:if test="${not empty errorMajor}">
                                    <div class="alert alert-danger py-2">
                                        <i class="bi bi-exclamation-triangle-fill me-1"></i>${errorMajor}
                                    </div>
                                </c:if>
                                <div class="mb-3">
                                    <label class="form-label fw-bold">Tên chuyên ngành <span class="text-danger">*</span></label>
                                    <input type="text" name="major_name" class="form-control"
                                           value="${majorNameInput}"
                                           placeholder="VD: Kỹ thuật phần mềm" required>
                                </div>
                            </div>
                            <div class="modal-footer">
                                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Hủy</button>
                                <button type="submit" class="btn btn-danger">
                                    <i class="bi bi-plus-circle me-1"></i> Thêm
                                </button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>

            <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
            <script>
                                                               function toggleRejectForm(id) {
                                                                   const row = document.getElementById(id);
                                                                   row.style.display = row.style.display === 'none' ? 'table-row' : 'none';
                                                               }

                                                               
                                                               window.addEventListener('load', function () {
                <c:if test="${not empty errorCampus}">
                                                                   new bootstrap.Modal(document.getElementById('modalAddCampus')).show();
                </c:if>
                <c:if test="${not empty errorMajor}">
                                                                   new bootstrap.Modal(document.getElementById('modalAddMajor')).show();
                </c:if>
                                                               });
            </script>

        </body>
    </html>
