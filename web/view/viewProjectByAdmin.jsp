<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <title>Đồ án</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">
        <link rel="stylesheet" href="css/projectrequest.css">
    </head>
    <body>
        <jsp:include page="headeradmin.jsp" />
        <div class="project-wrapper">
            <div class="project-card">

                <h2>
                    <i class="bi bi-journal-text text-danger"></i>
                    Đồ án
                </h2>

                <form action="viewProject" method="post">
                    <input type="hidden" name="id" value="${p.request_id}" />

                    <!-- ================== THÔNG TIN ĐỀ TÀI ================== -->
                    <div class="section-title">Thông tin đề tài</div>

                    <div class="form-group">
                        <label>Tên đề tài</label>
                        <input type="text" name="project_name" value="${p.project_name}" required>
                    </div>

                    <div class="form-group">
                        <label>Mô tả đề tài</label>
                        <textarea name="project_description" rows="4">${p.description}</textarea>
                    </div>

                    <div class="row-2">
                        <div class="form-group">
                            <label>Chuyên ngành</label>
                            <select name="major_id" required>
                                <c:forEach var="a" items="${listMajor}">
                                    <c:choose>
                                        <c:when test="${a.getMajorID() == p.getMajor()}">
                                            <option value="${a.getMajorID()}" selected>${a.getMajor_name()}</option>
                                        </c:when>
                                        <c:otherwise>
                                            <option value="${a.getMajorID()}">${a.getMajor_name()}</option>
                                        </c:otherwise>
                                    </c:choose>
                                </c:forEach>
                            </select>
                        </div>

                        <div class="form-group">
                            <label>Kỳ đăng ký</label>
                            <select name="semester_id" required>
                                <c:forEach var="s" items="${listSemester}">
                                    <c:choose>
                                        <c:when test="${s.semester_id == p.semester}">
                                            <option value="${s.semester_id}" selected>${s.semester_name}</option>
                                        </c:when>
                                        <c:otherwise>
                                            <option value="${s.semester_id}">${s.semester_name}</option>
                                        </c:otherwise>
                                    </c:choose>
                                </c:forEach>
                            </select>
                        </div>
                    </div>

                    <!-- ================== THÀNH VIÊN ================== -->
                    <div class="section-title">Thành viên nhóm</div>
                    <c:forEach var="a" items="${p.members}">
                        <input type="hidden" name="member_id" value="${a.prm_id}" />
                        <div class="row-2">
                            <div class="form-group">
                                <label>Mã SV</label>
                                <input type="text" name="member_code" value="${a.student_code}">
                            </div>
                            <div class="form-group">
                                <label>Họ tên</label>
                                <input type="text" name="member_name" value="${a.full_name}">
                            </div>
                        </div>
                    </c:forEach>

                    <!-- ================== TRẠNG THÁI ================== -->
                    <div class="section-title">Trạng thái</div>

                    <div class="form-group">
                        <label>Trạng thái xét duyệt</label>
                        <select name="status" id="statusSelect" onchange="handleStatusChange(this.value)">
                            <option value="0" ${p.ststus == 0 ? 'selected' : ''}>Chờ duyệt</option>
                            <option value="1" ${p.ststus == 1 ? 'selected' : ''}> Duyệt</option>
                            <option value="2" ${p.ststus == 2 ? 'selected' : ''}> Từ chối</option>
                        </select>
                    </div>

                    <!-- ================== LÝ DO TỪ CHỐI ================== -->
                    <div id="rejectNoteGroup" class="form-group"
                         style="${p.ststus == 2 ? 'display:block' : 'display:none'}">
                        <label style="color:#dc3545;">
                            <i class="bi bi-exclamation-circle me-1"></i>Lý do từ chối <span>*</span>
                        </label>
                        <textarea
                            name="reject_reason"
                            id="rejectNote"
                            rows="4"
                            class="reject-box"
                            placeholder="Nhập lý do từ chối..."
                            >${p.reject_reason}</textarea>
                    </div>

                    <!-- ================== ACTIONS ================== -->
                    <div class="form-actions">
                        <button type="submit" class="btn-submit" onclick="return validateForm()">
                            <i class="bi bi-floppy me-1"></i> Cập nhật đề tài
                        </button>
                    </div>

                    <div class="text-end mt-4">
                        <a href="admin" class="btn-back">
                            <i class="bi bi-arrow-left"></i> Back
                        </a>
                    </div>
                </form>
            </div>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
  
    </body>
</html>
