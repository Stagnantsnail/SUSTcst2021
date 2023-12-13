<%--
  Created by IntelliJ IDEA.
  User: DELL
  Date: 2023/6/2
  Time: 23:21
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>查询</title>
    <script src="https://cdn.bootcdn.net/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
    <link rel="stylesheet" href="https://cdn.bootcdn.net/ajax/libs/twitter-bootstrap/3.3.7/css/bootstrap.min.css">
    <script src="https://cdn.bootcdn.net/ajax/libs/twitter-bootstrap/3.3.7/js/bootstrap.min.js"></script>
    <link rel="stylesheet" href="https://cdn.bootcdn.net/ajax/libs/bootstrap-table/1.18.1/bootstrap-table.min.css">
    <script src="https://cdn.bootcdn.net/ajax/libs/bootstrap-table/1.18.1/bootstrap-table.min.js"></script>
    <script src="https://cdn.bootcdn.net/ajax/libs/bootstrap-table/1.18.1/locale/bootstrap-table-zh-CN.min.js"></script>
</head>
<body>
<table id="table"></table>

<script>
    $(function () {
        $('#table').bootstrapTable({
            url: 'queryServlet', // 数据请求的URL
            method: 'post',
            contentType: "application/x-www-form-urlencoded",
            dataType: 'json',
            pagination: true, // 是否显示分页条
            sidePagination: 'server', // 分页方式：服务器端分页
            pageSize: 10, // 每页显示的行数
            pageList: [10, 20, 50], // 可供选择的每页显示的行数
            queryParams: queryParams, // 请求参数
            columns: [{
                field: 'department_id',
                title: '部门编号'
            }, {
                field: 'name',
                title: '部门名称'
            }, {
                field: 'leader',
                title: '部门负责人'
            }, {
                field: 'manpower',
                title: '部门编制'
            }, {
                field: 'duty',
                title: '部门职责'
            }]
        });
    });

    function queryParams(params) {
        return {
            offset: params.offset, // 起始行索引
            limit: params.limit // 每页显示的行数
        }
    }
</script>
</body>
</html>