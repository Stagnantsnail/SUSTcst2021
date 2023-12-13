<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="utf-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <!-- 使用BootStrap,上述3个meta标签必须放在最前面，任何其他内容都必须跟随其后！ -->
    <title>SpringMVC 项目 首页</title>

    <!-- 新 Bootstrap 的核心 CSS 文件 -->
    <link rel="stylesheet" href="//cdn.bootcss.com/bootstrap/3.3.5/css/bootstrap.min.css">

    <!-- HTML5 shim and Respond.js for IE8 support of HTML5 elements and media queries -->
    <!-- WARNING: Respond.js doesn't work if you view the page via file:// -->
    <!--[if lt IE 9]>
    <script src="//cdn.bootcss.com/html5shiv/3.7.2/html5shiv.min.js"></script>
    <script src="//cdn.bootcss.com/respond.js/1.4.2/respond.min.js"></script>
    <![endif]-->

    <!-- jQuery文件。务必在bootstrap.min.js 之前引入 -->
    <script src="//cdn.bootcss.com/jquery/1.11.3/jquery.min.js"></script>

    <!-- Bootstrap 核心 JavaScript 文件 -->
    <script src="//cdn.bootcss.com/bootstrap/3.3.5/js/bootstrap.min.js"></script>

</head>
<body>
<h1>用户登录成功</h1>

    <h3>ID:${user.id}, 用户名：${user.userName}, 地址：${user.address}<br>取存储在RequestScope的属性user

    <h3>RequestScope: ID:${requestScope.user.id}, 用户名：${requestScope.user.userName}, 地址：${requestScope.user.address}<br>

    <h3>SessionScope: ID:${sessionScope.user.id}, 用户名：${sessionScope.user.userName}, 地址：${sessionScope.user.address}<br>

    <h3>ID:${User.id}, 用户名：${User.userName}, 地址：${User.address}<br>

    <H2>注意requestScope, sessionScope的区别！</H2>
    </br>--CS2018,USTS.2020-02-10</h3>

        <%--<jsp:forward page="/index.jsp" />--%>
      <SCRIPT>
          window.location="${pageContext.request.contextPath}/index.jsp";
      </SCRIPT>
</body>
</html>
