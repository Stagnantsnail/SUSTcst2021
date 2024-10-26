<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="dto.StudentScore" %>
<html>
<head>
    <title>学生成绩列表</title>
    <style>
        .red { color: #ff0000; }
    </style>
</head>
<body>
<h1>学生成绩列表</h1>
<table border="1">
    <tr>
        <th>序号</th>
        <th>班级</th>
        <th>姓名</th>
        <th>成绩</th>
        <th>备注</th>
        <th>操作</th>
    </tr>
    <%
        List<StudentScore> scores = (List<StudentScore>) request.getAttribute("scores");
        if (scores != null && !scores.isEmpty()) {
            for (StudentScore score : scores) {
    %>
    <tr>
        <td><%= score.getId() %></td>
        <td><%= score.getClassName() %></td>
        <td><%= score.getStuName() %></td>
        <td class="<%= score.getRemark().equals("不及格") ? "red" : "" %>"><%= score.getGrade() %></td>
        <td class="<%= score.getRemark().equals("不及格") ? "red" : "" %>"><%= score.getRemark() %></td>
        <td>
            <a href="editScore?id=<%= score.getId() %>">修改</a>
            <a href="studentScores" onclick="return confirm('确定要删除吗？')" data-id="<%= score.getId() %>">删除</a>
        </td>
    </tr>
    <%
        }
    } else {
    %>
    <tr>
        <td colspan="6">没有成绩记录</td>
    </tr>
    <%
        }
    %>
</table>
</body>
</html>