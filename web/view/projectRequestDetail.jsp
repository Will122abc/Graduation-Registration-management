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
        <jsp:include page="header.jsp" />
        <div class="project-wrapper">
            <div class="project-card">
                <h2>Đồ án</h2>
                <form action="projectdetail" method="post">
                    <input type="hidden" name="id" value="${p.request_id}" />

               
                    <div class="section-title">Thông tin đề tài</div>

                    <div class="form-group">
                        <label>Tên đề tài</label>
                        <input type="text" name="project_name" value="${p.project_name}" required>
                    </div>

                    <div class="form-group">
                        <label>Mô tả đề tài</label>
                        <textarea name="project_description" rows="4" required>${p.description}</textarea>
                    </div>

                    <div class="form-group">
                        <label>Chuyên ngành</label>
                        <select name="major_id" required>
                            <c:forEach var="a" items="${listMajor}">
                                <option value="${a.getMajorID()}"
                                        ${a.getMajorID() == p.getMajor() ? 'selected' : ''}>
                                    ${a.getMajor_name()}
                                </option>
                            </c:forEach>
                        </select>
                    </div>

                   
                    <c:if test="${not empty p.reject_reason}">
                        <div class="form-group">
                            <label class="text-danger fw-bold">
                                <i class="bi bi-x-circle-fill me-1"></i>Lý do từ chối
                            </label>
                            <textarea rows="3" class="form-control bg-light text-danger"
                                      readonly>${p.reject_reason}</textarea>
                        </div>
                    </c:if>

                    
                    <div class="section-title">Thành viên nhóm</div>

                    <c:forEach var="a" items="${p.members}">
                        <input type="hidden" name="member_id" value="${a.prm_id}" />
                        <div class="row-2">
                            <div class="form-group">
                                <label>Mã SV</label>
                                <input type="text" name="member_code" value="${a.student_code}" required>
                            </div>
                            <div class="form-group">
                                <label>Họ tên</label>
                                <input type="text" name="member_name" value="${a.full_name}" required>
                            </div>
                        </div>
                    </c:forEach>

                    <div class="form-actions">
                        <button type="submit" class="btn-submit">
                            Cập nhật đề tài
                        </button>
                    </div>

                    <div class="text-end mt-4">
                        <a href="home" class="btn-back">
                            <i class="bi bi-arrow-left me-1"></i> Back
                        </a>
                    </div>

                </form>
            </div>
        </div>
        <jsp:include page="footer.jsp" />
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>
