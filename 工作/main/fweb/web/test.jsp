<%--
  Created by IntelliJ IDEA.
  User: shixi2501
  Date: 2024/10/15
  Time: 14:18
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>

    <script src="js/jquery-3.0.0.js"></script>
    <script>
        function doAjax() {
            $.ajax({
                type:"get",
                url:"ajaxServlet",
                data:{
                    name:$("#name").val(),

                },
                dataType:"json",
                success:function (data) {
                    $("#score").val(data.score);
                    $("#class").val(data.studentClass);
                    $("#subject").val(data.subject);
                },
                error:function () {
                    alert("GG");
                }
            })
        }
    </script>
</head>
<body>
    <input id="name" onblur="doAjax()">
    <input id="class">
    <input id="subject">
    <input id="score">
</body>
</html>
