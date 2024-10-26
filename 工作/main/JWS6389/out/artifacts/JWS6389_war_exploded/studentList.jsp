<%@ page import="java.util.ArrayList" %>
<%@ page import="dto.StudentScoreDto" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>学生选课列表</title>
    <style>
        body {
            font-family: Arial, sans-serif;
        }
        table {
            text-align: center;
            width: 80%;
            margin-left: 10%;
            border-collapse: collapse;
        }
        th, td {
            border: 1px solid black;
            padding: 8px;
        }
        .fail {
            color: red;
        }
    </style>
</head>
<body>
<form action="studentListServlet" method="get">
    姓名：<input name="um">
    <br/>
    班级：<select name="classId">
    <%
        ArrayList<StudentScoreDto> clist = (ArrayList<StudentScoreDto>) request.getAttribute("classList");
        for (StudentScoreDto c : clist) {
    %>
    <option value="<%= c.getClassId() %>"><%= c.getClassName() %></option>
    <%
        }
    %>
</select>
    <br/>
    <input type="submit" value="查询">
</form>
<table>
    <thead>
    <tr>
        <th>序号</th>
        <th>班级</th>
        <th>姓名</th>
        <th>成绩</th>
        <th>备注</th>
        <th>操作</th>
    </tr>
    </thead>
    <tbody>
    <%
        int row = 1;
        ArrayList<StudentScoreDto> list = (ArrayList<StudentScoreDto>) request.getAttribute("list");
        for (StudentScoreDto s : list) {
    %>
    <tr>
        <td><%= row %></td>
        <td><%= s.getClassName() %></td>
        <td><%= s.getStuName() %></td>
        <td class="<%= s.getGrade() < 60 ? "fail" : "" %>"><%= s.getGrade() %></td>
        <td class="<%= s.getGrade() < 60 ? "fail" : "" %>"><%= s.getRemark() %></td>
        <td>
            <a href="deleteUpdateServlet?doType=edit&stuId=<%= s.getStuId() %>">修改</a>&nbsp;&nbsp;
            <a href="deleteUpdateServlet?doType=del&stuId=<%= s.getStuId() %>">删除</a>
        </td>
    </tr>
    <%
            row++;
        }
    %>
    </tbody>
</table>
共有：<%= list == null ? 0 : list.size() %>条数据
</body>
</html>