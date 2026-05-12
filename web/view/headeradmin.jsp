<%-- 
    Document   : headeradmin
    Created on : Mar 6, 2026, 7:21:09 PM
    Author     : admin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
         <div class="d-flex justify-content-between align-items-center mb-4 bg-white p-3 rounded-2 shadow-sm border">
                <div class="d-flex align-items-center">
                    <img src="https://diendantructuyen.com/wp-content/uploads/2025/06/logo-truong-dai-hoc-fpt-vector-2.jpg"
                         style="max-height:40px;">
                    <div class="vr mx-3"></div>
                    <h5 class="fw-bold mb-0">HỆ THỐNG QUẢN TRỊ</h5>
                </div>

                <div class="dropdown">
                    <button class="btn btn-outline-dark dropdown-toggle"
                            type="button"
                            data-bs-toggle="dropdown">
                        <i class="bi bi-person-circle text-danger me-2"></i>
                        <strong>Admin</strong>
                    </button>
                    <ul class="dropdown-menu dropdown-menu-end">
                        <li><a class="dropdown-item text-danger" href="logout">Đăng xuất</a></li>
                    </ul>
                </div>
            </div>

    </body>
</html>
