<%--
  Created by IntelliJ IDEA.
  User: tyz
  Date: 2023/3/9
  Time: 15:47
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<h1>
    操作成功

</h1>
<p>2秒后跳回主界面</p>

<script>
    window.onload=function () {
    setTimeout(function () {
    window.location.href="/u_war_exploded/index.jsp"
    },2000)
    }
</script>
</body>
</html>
