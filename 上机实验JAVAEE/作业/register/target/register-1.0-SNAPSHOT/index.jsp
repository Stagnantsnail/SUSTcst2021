<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Register</title>
    <link rel="stylesheet" href="https://cdn.bootcdn.net/ajax/libs/twitter-bootstrap/4.6.0/css/bootstrap.min.css">
    <script type="text/javascript" src="https://cdn.bootcdn.net/ajax/libs/jquery/3.6.0/jquery.min.js"></script>
    <script type="text/javascript" src="https://cdn.bootcdn.net/ajax/libs/popper.js/2.9.3/umd/popper.min.js"></script>
    <script type="text/javascript" src="https://cdn.bootcdn.net/ajax/libs/twitter-bootstrap/4.6.0/js/bootstrap.min.js"></script>
    <script type="text/javascript" src="js/layer/layer.js"></script>
    <script type="text/javascript" src="js/register.js"></script>
    <script src="https://ajax.aspnetcdn.com/ajax/jquery/jquery-3.5.1.min.js"></script>
    <script src="https://cdn.bootcdn.net/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
    <script>
        function register() {
            var username = $("#username").val();
            var password = $("#password").val();
            var repassword = $("#repassword").val();

            if (username == '' || password == '' || repassword == '') {
                alert("用户名和密码不能为空！");
                return;
            }

            if (password != repassword) {
                alert("两次输入的密码不一致！");
                return;
            }

            $.ajax({
                url: "doRegister",
                type: "POST",
                dataType: "json",
                data: {
                    username: username,
                    password: password
                },
                success: function (result) {
                    if (result.success) {
                        alert("注册成功！");
                        window.location.href = "login.html";
                    } else {
                        alert(result.message);
                    }
                },
                error: function () {
                    alert("请求失败！");
                }
            });
        }
    </script>
</head>
<body>
<div class="container">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="card">
                <div class="card-header">
                    <h2>欢迎注册</h2>
                </div>
                <div class="card-body">
<%--                    <form>--%>
<%--                        <div class="form-group">--%>
<%--                            <label>Username:</label>--%>
<%--                            <input type="text" id="username" name="username" class="form-control">--%>
<%--                        </div>--%>
<%--                        <div class="form-group">--%>
<%--                            <label>Password:</label>--%>
<%--                            <input type="password" id="password" name="password" class="form-control">--%>
<%--                        </div>--%>
<%--                        <div class="form-group">--%>
<%--                            <label>Re-enter Password:</label>--%>
<%--                            <input type="password" id="repassword" name="repassword" class="form-control">--%>
<%--                        </div>--%>
<%--                        <div class="form-group form-check">--%>
<%--                            <input type="checkbox" id="rememberme" name="rememberme" class="form-check-input">--%>
<%--                            <label class="form-check-label">Remember me</label>--%>
<%--                        </div>--%>
<%--                        <button type="button" class="btn btn-primary" onclick="doRegister()">Register</button>--%>
<%--                    </form>--%>
                    <form>
                        <label for="username">用户名：</label>
                        <input type="text" id="username" name="username"><br><br>
                        <label for="password">密码：</label>
                        <input type="password" id="password" name="password"><br><br>
                        <label for="repassword">确认密码：</label>
                        <input type="password" id="repassword" name="repassword"><br><br>
                        <input type="button" value="Register" onclick="register()">
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>