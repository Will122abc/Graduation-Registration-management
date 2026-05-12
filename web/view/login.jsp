<%@page contentType="text/html;charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Đăng nhập</title>


    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <link rel="stylesheet" href="css/login.css">
</head>

<body>

<div class="text-center mt-5">
    <h1 class="fw-bold">Đăng nhập</h1>
    <p class="text-muted">Cung cấp thông tin đăng nhập hợp lệ</p>
</div>

<div class="container mt-5">
    <div class="row justify-content-center align-items-center">

        <div class="col-md-5 text-center">
            <img src="https://www.gddt.edu.vn/media/6/2024/01/logo-dai-hoc-fpt.png"
                 class="img-fluid login-img">
        </div>

        <div class="col-md-4">
            <div class="card login-card">
                <div class="card-body p-4">

                    <form action="login" method="post">

                        <div class="mb-3">
                            <label class="form-label fw-bold">Username</label>
                            <input type="text" name="username"
                                   class="form-control"
                                   value="${userlogin}"
                                   placeholder="Username">
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-bold">Password</label>
                            <input type="password" name="password"
                                   class="form-control"
                                   value="${passlogin}"
                                   placeholder="Password">
                        </div>

                        <div class="d-grid">
                            <button class="btn btn-info text-white fw-bold py-2">
                                Đăng nhập
                            </button>
                        </div>
                    </form>

                    <div class="text-center mt-3">
                        <p>
                            Chưa có tài khoản?
                            <a href="register" class="login-link">Đăng ký</a>
                        </p>
                    </div>
                    <div class="text-center mt-3" style="color: red">${loginfail}</div>
              
                </div>
            </div>
        </div>

    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
 <script>
        var params = new URLSearchParams(window.location.search);
        if (params.get('success') === 'true') {
            alert('Đăng ký thành công!');
        }
    </script>
</html>
