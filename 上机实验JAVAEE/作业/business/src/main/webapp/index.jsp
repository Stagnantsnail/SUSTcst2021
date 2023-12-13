<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>部门管理系统</title>
    <script src="https://cdn.bootcdn.net/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
    <link rel="stylesheet" href="https://cdn.bootcdn.net/ajax/libs/twitter-bootstrap/3.3.7/css/bootstrap.min.css">
    <script src="https://cdn.bootcdn.net/ajax/libs/twitter-bootstrap/3.3.7/js/bootstrap.min.js"></script>
</head>
<body>
<div class="container">
    <h1>部门管理系统</h1>
    <hr>
    <div class="row">
        <div class="col-md-2">
            <ul class="nav nav-pills nav-stacked">
                <li><a href="query.jsp">查询部门</a></li>
                <li><a href="add.jsp">添加部门</a></li>
                <li><a href="delete.jsp">删除部门</a></li>
                <li><a href="update.jsp">修改部门</a></li>
            </ul>
        </div>
        <div class="col-md-10">
            <iframe src="query.jsp" frameborder="0" width="100%" height="600"></iframe>
        </div>
    </div>
</div>
</body>
</html>