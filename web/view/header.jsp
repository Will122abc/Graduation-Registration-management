<%-- 
    Document   : header
    Created on : Feb 4, 2026, 7:37:35 PM
    Author     : admin
--%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">

       
        <link rel="stylesheet" href="css/home.css">
          
    <link rel="stylesheet" href="css/mobile.css">
    </head>
    <body>
         <nav class="navbar navbar-expand-lg bg-white shadow-sm px-2">
            <div class="container-fluid">

                <a class="navbar-brand" href="home">
                    <img src="https://diendantructuyen.com/wp-content/uploads/2025/06/logo-truong-dai-hoc-fpt-vector-2.jpg">
                </a>

                <button class="navbar-toggler" type="button"
                        data-bs-toggle="collapse"
                        data-bs-target="#menu">
                    <span class="navbar-toggler-icon"></span>
                </button>

                <div class="collapse navbar-collapse justify-content-end" id="menu">
                    <ul class="navbar-nav fw-semibold">
                        <li class="nav-item"><a class="nav-link" href="home">Trang chủ</a></li>
                        <li class="nav-item"><a class="nav-link" href="registerproject">Đăng ký đồ án</a></li>
                        <li class="nav-item"><a class="nav-link" href="project">Đơn từ</a></li>
                         <li class="nav-item"><a class="nav-link" href="StudentProject">Đồ án</a></li>
                            <c:if test="${sessionScope.account == null}">
                            <li class="nav-item">
                                <a class="nav-link" href="login">Đăng nhập</a>
                            </li>
                            <li class="nav-item">
                                <a class="nav-link text-danger" href="register">Đăng ký</a>
                            </li>
                        </c:if>

                        <c:if test="${sessionScope.account != null}">
                          
                            <li class="nav-item d-flex align-items-center">
                                <span class="nav-link">
                                    Xin chào, <b>${sessionScope.account.username}</b>
                                </span>
                            </li>

                            <!-- Avatar CLICK dropdown -->
                            <li class="nav-item dropdown">
                                <a class="nav-link dropdown-toggle p-0 ms-2"
                                   href="#"
                                   role="button"
                                   data-bs-toggle="dropdown"
                                   aria-expanded="false">

                                    <div class="rounded-circle bg-secondary text-white
                                         d-flex justify-content-center align-items-center"
                                         style="width:36px;height:36px;">
                                        <i class="bi bi-person-fill fs-5"></i>
                                    </div>
                                </a>

                                <ul class="dropdown-menu dropdown-menu-end shadow">
                                    <li>
                                        <a class="dropdown-item" href="infor?id=${sessionScope.account.accountId}">
                                            <i class="bi bi-person me-2"></i>
                                            Thông tin tài khoản
                                        </a>
                                    </li>
                                    <li><hr class="dropdown-divider"></li>
                                    <li>
                                        <a class="dropdown-item text-danger" href="logout">
                                            <i class="bi bi-box-arrow-right me-2"></i>
                                            Đăng xuất
                                        </a>
                                    </li>
                                </ul>
                            </li>
                        </c:if>
                    </ul>
                </div>

            </div>
        </nav>
    </body>
</html>
