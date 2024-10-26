<%@ page import="java.util.ArrayList" %>
<%@ page import="dto.resultDto" %>
<%@ page import="dto.cDto" %><%--
  Created by IntelliJ IDEA.
  User: shixi2501
  Date: 2024/10/16
  Time: 9:38
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <style>
        table {
            text-align: center;
        }
    </style>
</head>
<body>
<form action="studentListServlet" method="get">
    所属班级：<select name="cname">
    <option value="">全部</option>
    <% if (request.getAttribute("clist") != null) {
        ArrayList<cDto> clist = (ArrayList<cDto>) request.getAttribute("clist");
        for (cDto c : clist) { %>
    <option value="<%=c.getCid()%>"><%=c.getCname()%></option>
    <% } } %>
</select>
    <br/>
    姓名：<input name="um" maxlength="10">
    <br/>
    <input type="submit" value="查询">
</form>
<table border="1" style="width: 80%; margin-left: 10%">
    <tr>
        <td>序号</td>
        <td>班级</td>
        <td>姓名</td>
        <td>成绩</td>
        <td>备注</td>
        <td>操作</td>
    </tr>
    <% int i = 0;
        int row = 1;
        if (request.getAttribute("list") != null) {
            ArrayList<resultDto> list = (ArrayList<resultDto>) request.getAttribute("list");
            i = list.size();
            for (resultDto s : list) { %>
    <tr>
        <td><%=row%></td>
        <td><%=s.getCname()%></td>
        <td><%=s.getSname()%></td>
        <td style="<%=(s.getScore() < 60 ? "color: red;" : "")%>"><%=s.getScore()%></td>
        <td style="<%=(s.getScore() < 60 ? "color: red;" : "")%>"><%=s.getTname()%></td>
        <td>
            <a href="deleteUpdateServlet?doType=edit&sid=<%=s.getSid()%>&cid=<%=s.getCid()%>">修改</a>&nbsp;&nbsp;&nbsp;&nbsp;
            <a href="deleteUpdateServlet?doType=del&sid=<%=s.getSid()%>&cid=<%=s.getCid()%>">删除</a>
        </td>
    </tr>
    <%       row++;
    }
    }
    %>
</table>
共计：<%=i%>人
</body>
</html>