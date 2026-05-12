<%@page contentType="text/html;charset=UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Đăng ký</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="css/register.css">
    </head>
    <body>

        <div class="text-center mt-5">
            <h1 class="fw-bold">Đăng ký</h1>
        </div>

        <div class="container mt-5">
            <div class="row justify-content-center align-items-center">

                <div class="col-md-4 text-center">
                    <img src="https://www.gddt.edu.vn/media/6/2024/01/logo-dai-hoc-fpt.png"
                         class="img-fluid register-img">
                </div>

                <div class="col-md-6">
                    <div class="card register-card">
                        <div class="card-body p-4">

                            <form action="register" method="post">
                                <div class="row">

                                    <!-- CỘT TRÁI -->
                                    <div class="col-md-6">

                                        <div class="mb-3">
                                            <label class="form-label fw-bold">Username</label>
                                            <input type="text" name="username"
                                                   class="form-control"
                                                   placeholder="Username"
                                                   value="${username}" required>
                                        </div>

                                        <div class="mb-3">
                                            <label class="form-label fw-bold">Password</label>
                                            <input type="text" name="password"
                                                   class="form-control"
                                                   placeholder="Password"
                                                   value="${password}" required>
                                        </div>

                                        <div class="mb-3">
                                            <label class="form-label fw-bold">Full Name</label>
                                            <input type="text" name="fullname"
                                                   class="form-control"
                                                   placeholder="Full Name"
                                                   value="${fullname}" required>
                                        </div>

                                        <div class="mb-3">
                                            <label class="form-label fw-bold">Student ID</label>
                                            <input type="text" name="studentID"
                                                   class="form-control"
                                                   placeholder="Student ID"
                                                   value="${studentID}" required>
                                        </div>

                                    </div>

                                    <!-- CỘT PHẢI -->
                                    <div class="col-md-6">

                                        <div class="mb-3">
                                            <label class="form-label fw-bold">Phone</label>
                                            <input type="text" name="phone"
                                                   class="form-control"
                                                   placeholder="Phone"
                                                   value="${phone}" required>
                                        </div>

                                        <div class="mb-3">
                                            <label class="form-label fw-bold">Email</label>
                                            <input type="email" name="email"
                                                   class="form-control"
                                                   placeholder="Email"
                                                   value="${email}" required>
                                        </div>

                                        <div class="mb-3">
                                            <label class="form-label fw-bold">Major</label>
                                            <select name="major" class="form-control" required>
                                                <option value="">-- Chọn Chuyên Ngành --</option>
                                                <c:forEach var="a" items="${majorlist}">'
                                                    <c:if test="${major==a.getMajorID()}">
                                                        <option value="${a.getMajorID()}" selected>${a.getMajor_name()}</option>
                                                    </c:if>
                                                    <c:if test="${major!=a.getMajorID()}">
                                                        <option value="${a.getMajorID()}" >${a.getMajor_name()}</option>
                                                    </c:if>

                                                </c:forEach>
                                            </select>
                                        </div>

                                        <div class="mb-3">
                                            <label class="form-label fw-bold">Campus</label>
                                            <select name="campus" class="form-control" required>
                                                <option value="">-- Chọn campus --</option>
                                                <c:forEach var="a" items="${listcampus}">
                                                    <c:if test="${campus==a.getCampusID()}">
                                                        <option value="${a.getCampusID()}" selected>${a.campus_name}</option>
                                                    </c:if>
                                                    <c:if test="${campus!=a.getCampusID()}">
                                                        <option value="${a.getCampusID()}">${a.campus_name}</option>
                                                    </c:if>

                                                </c:forEach>
                                            </select>
                                        </div>

                                    </div>

                                </div>

                                <div class="d-grid mt-4">
                                    <button type="submit"
                                            class="btn btn-info text-white fw-bold py-2">
                                        Đăng ký
                                    </button>
                                </div>

                                <div class="text-center mt-3" style="color: red">${error}</div>

                            </form>

                            <div class="text-center mt-3">
                                <p class="mb-0">
                                    Đã có tài khoản?
                                    <a href="login" class="text-decoration-none fw-semibold text-info">Đăng nhập</a>
                                    |
                                    <a href="home" class="text-decoration-none fw-semibold text-info">Trang chủ</a>
                                </p>
                            </div>

                        </div>
                    </div>
                </div>

            </div>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>