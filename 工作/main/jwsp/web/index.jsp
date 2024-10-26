<%--
  Created by IntelliJ IDEA.
  User: shixi2501
  Date: 2024/10/14
  Time: 9:41
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <title>$Title$</title>
</head>

<body>
<form action="tServlet" method="post">
  用户名：<input name="usn" id="username"><br>
  密码:<input name="psw" ><br>
  信息：<input name="mes" readonly id="mesInput"><br>
  <input type="submit">
</form>
<script>
  document.getElementById('username').addEventListener('input', function() {
    const username = this.value;
    fetch('getInfo?usn=' + encodeURIComponent(username))
            .then(response => response.text())
            .then(data => {
              document.getElementById('mesInput').value = data;
            })
            .catch(error => {
              console.error('Error fetching data:', error);
            });
  });
</script>
</body>
</html>

