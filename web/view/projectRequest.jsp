<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
        <title>Đăng ký đề tài đồ án</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">
        <link rel="stylesheet" href="css/projectrequest.css">
    </head>
    <body>
        <jsp:include page="header.jsp" />
        <div class="project-wrapper">
            <div class="project-card">

                <h2>Đăng ký đề tài đồ án</h2>

                <c:if test="${not empty error}">
                    <div class="alert alert-danger fw-bold">
                        <i class="bi bi-exclamation-triangle-fill me-2"></i>
                        ${error}
                    </div>
                </c:if>

                <form action="registerproject" method="post">

                    <div class="section-title">Thông tin đề tài</div>

                    
                    <div class="form-group">
                        <label>Kỳ đăng ký</label>
                        <select name="semester_id" required>
                            <option value="">-- Chọn kỳ đăng ký --</option>
                            <c:forEach var="s" items="${listSemester}">
                                <option value="${s.semester_id}"
                                        ${s.semester_id == param.semester_id ? 'selected' : ''}>
                                    ${s.semester_name} (${s.start_date} → ${s.end_date})
                                </option>
                            </c:forEach>
                        </select>
                    </div>

                    <div class="form-group">
                        <label>Tên đề tài</label>
                        <input type="text" name="project_name" 
                               value="${param.project_name}" required>
                    </div>

                    <div class="form-group">
                        <label>Mô tả đề tài</label>
                        <textarea name="project_description" rows="4" required>${param.project_description}</textarea>
                    </div>

                    <div class="form-group">
                        <label>Chuyên ngành</label>
                        <select name="major_id" required>
                            <option value="">-- Chọn chuyên ngành --</option>
                            <c:forEach var="a" items="${listMajor}">
                                <option value="${a.getMajorID()}"
                                        ${a.getMajorID() == param.major_id ? 'selected' : ''}>
                                    ${a.getMajor_name()}
                                </option>
                            </c:forEach>
                        </select>
                    </div>

                   
                    <div class="section-title">Thành viên nhóm</div>

                    <div class="row-2">
                        <div class="form-group">
                            <label>Mã SV</label>
                            <input type="text" name="member_code1" 
                                   value="${param.member_code1}" placeholder="Mã SV" required>
                        </div>
                        <div class="form-group">
                            <label>Họ tên</label>
                            <input type="text" name="member_name1" 
                                   value="${param.member_name1}" placeholder="Họ tên" required>
                        </div>
                    </div>

                    <div class="row-2">
                        <div class="form-group">
                            <input type="text" name="member_code2" 
                                   value="${param.member_code2}" placeholder="Mã SV" required>
                        </div>
                        <div class="form-group">
                            <input type="text" name="member_name2" 
                                   value="${param.member_name2}" placeholder="Họ tên" required>
                        </div>
                    </div>

                    <div class="row-2">
                        <div class="form-group">
                            <input type="text" name="member_code3" 
                                   value="${param.member_code3}" placeholder="Mã SV" required>
                        </div>
                        <div class="form-group">
                            <input type="text" name="member_name3" 
                                   value="${param.member_name3}" placeholder="Họ tên" required>
                        </div>
                    </div>

                    <div class="row-2">
                        <div class="form-group">
                            <input type="text" name="member_code4" 
                                   value="${param.member_code4}" placeholder="Mã SV" required>
                        </div>
                        <div class="form-group">
                            <input type="text" name="member_name4" 
                                   value="${param.member_name4}" placeholder="Họ tên" required>
                        </div>
                    </div>

                    <div class="row-2">
                        <div class="form-group">
                            <input type="text" name="member_code5" 
                                   value="${param.member_code5}" placeholder="Mã SV" required>
                        </div>
                        <div class="form-group">
                            <input type="text" name="member_name5" 
                                   value="${param.member_name5}" placeholder="Họ tên" required>
                        </div>
                    </div>

                    <div class="text-end mt-4">
                        <a href="home" class="btn-back">
                            <i class="bi bi-arrow-left me-1"></i> Back
                        </a>
                    </div>

                    <div class="form-actions">
                        <button type="submit" class="btn-submit">
                            Đăng ký đề tài
                        </button>
                    </div>

                </form>
            </div>
        </div>
        <jsp:include page="footer.jsp" />
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>
