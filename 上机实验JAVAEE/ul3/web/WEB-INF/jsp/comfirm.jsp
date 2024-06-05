<%--
  Created by IntelliJ IDEA.
  User: tyz
  Date: 2023/3/9
  Time: 14:12
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<table style="text-align: right;width: 600px;line-height: 30px">
    <tr>
        <td>
            商品名称
            <input type="text" name="goodsName" value="${sessionScope.addGoods.goodsName}" disabled>
        </td>
        <td>
            商品类别
            <input type="text" value="${sessionScope.addGoods.type}" disabled>
        </td>
    </tr>
    <tr>
        <td>
            产地
            <input type="text" name="createPlace" value="${sessionScope.addGoods.createPlace}" disabled>
        </td>
        <td>
            价格
            <input type="text" name="price" value="${sessionScope.addGoods.price}" disabled>
        </td>
    </tr>
    <tr>
        <td>
            生产日期
            <input type="text" name="createPlace" value="${sessionScope.addGoods.createTime}" disabled>
        </td>
        <td>
            生产商
            <input type="text" name="producer" value="${sessionScope.addGoods.producer}" disabled>
        </td>


    </tr>



</table>
<div>
    <button id="Ok">确定</button>
    <button id="notOk">取消</button>
</div>

<script>
    window.onload=function () {
    document.getElementById("Ok").onclick=function () {

        window.location.href="http://localhost:8080/u3_war/addOrUpdate"
    }
    document.getElementById("notOk").onclick=function () {

        window.location.href="http://localhost:8080/u3_war/successLogin"
    }

    }
</script>
</body>
</html>
