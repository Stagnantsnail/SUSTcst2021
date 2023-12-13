<%--
  Created by IntelliJ IDEA.
  User: DELL
  Date: 2023/6/3
  Time: 10:47
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>添加</title>
    <script src="https://cdn.bootcdn.net/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
    <link rel="stylesheet" href="https://cdn.bootcdn.net/ajax/libs/twitter-bootstrap/3.3.7/css/bootstrap.min.css">
    <script src="https://cdn.bootcdn.net/ajax/libs/twitter-bootstrap/3.3.7/js/bootstrap.min.js"></script>
</head>
<body>
<div class="container">
    <h1>添加部门</h1>
    <hr>
    <form class="form-horizontal" action="addServlet" method="post">
        <div class="form-group">
            <label for="name" class="col-sm-2 control-label">部门名称</label>
            <div class="col-sm-10">
                <input type="text" class="form-control" id="name" name="name" placeholder="请输入部门名称">
            </div>
        </div>
        <div class="form-group">
            <label for="leader" class="col-sm-2 control-label">部门负责人</label>
            <div class="col-sm-10">
                <input type="text" class="form-control" id="leader" name="leader" placeholder="请输入部门负责人">
            </div>
        </div>
        <div class="form-group">
            <label for="manpower" class="col-sm-2 control-label">部门编制</label>
            <div class="col-sm-10">
                <input type="number" class="form-control" id="manpower" name="manpower" placeholder="请输入部门编制">
            </div>
        </div>
        <div class="form-group">
            <label for="duty" class="col-sm-2 control-label">部门职责</label>
            <div class="col-sm-10">
                <textarea class="form-control" id="duty" name="duty" rows="3" placeholder="请输入部门职责"></textarea>
            </div>
        </div>
        <div class="form-group">
            <div class="col-sm-offset-2 col-sm-10">
                <button type="submit" class="btn btn-primary">添加</button>
            </div>
        </div>
    </form>
</div>
</body>
</html>
