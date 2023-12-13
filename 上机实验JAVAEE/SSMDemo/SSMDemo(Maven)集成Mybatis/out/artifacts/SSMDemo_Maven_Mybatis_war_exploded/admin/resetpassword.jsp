<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>重置密码</title>
    <link rel="stylesheet" type="text/css" href="../js/easyui/themes/default/easyui.css">
    <link rel="stylesheet" type="text/css" href="../js/easyui/themes/icon.css">
    <link rel="stylesheet" type="text/css" href="../js/easyui/demo/demo.css">
    <script type="text/javascript" src="../js/easyui/jquery.min.js"></script>
    <script type="text/javascript" src="../js/easyui/jquery.easyui.min.js"></script>

    <%--<link rel="stylesheet" type="text/css" href="../js/easyui/themes/gray/easyui.css">--%>
    <link rel="stylesheet" type="text/css" href="../css/icon.css">


</head>
<body >
<!--<div id="login" class="easyui-window" style="padding-top: 5px;padding-left: 15px"  data-options="modal:true,close:true,iconCls:'Lockgo',minimizable:false">-->
<div id="resetpasswd" class="easyui-window" title="重置密码"
     data-options="modal:true,closed:false,iconCls:'Lockgo',minimizable:false"
     style="width:400px;padding:20px 70px 20px 70px;">
    <form id="resetForm" action="../userController/resetpassword" method="post">

    <div style="text-align: center;color: red;" id="showMsg"></div>

    <table>
        <tr>
            <td width="30%">
                <div style="margin-bottom: 10px; ">
                    用户ID
                </div>
            </td>
            <td width="70%">
                <input id="uid" class="easyui-textbox" name="id" type="text" style="width: 100%"
                       data-options="prompt:'用户ID',required:true">
            </td>
        </tr>
        <tr>
            <td width="30%">
                <div style="margin-bottom:10px">
                    用户名
                </div>
            </td>
            <td width="70%">
                <div style="margin-bottom:10px">
                    <input class="easyui-textbox" type="text" id="userName" name="userName" style="height:30px;padding:12px"
                           data-options="prompt:'用户名',iconCls:'icon-man',iconWidth:38,required:true" />
                </div>
            </td>
        </tr>
    </table>
    </form>
</div>

<script type="text/javascript">
    var isCheckCodeSuccess = false;     // 设置验证成功标志
    $(function() {
        $("#resetpasswd").dialog({
            title: '重置密码',
            backcolor: '#00f',
            iconCls: 'icon-lock',
            width: '420',
            height: '250',
            closable: false,
            minimizable: false,
            maximizable: false,
            resizable: false,
            modal: true,
            closed: false
            ,
            buttons: [{
                text: '确定',
                iconCls: 'icon-ok',
                handler: function () {
                    doReset();
                }
            },
                {
                    text: '取消',
                    iconCls: 'icon-cancel',
                    handler: function () {
                        $("#login").dialog("close");
                    }

                }]
        });
    });

    function doReset(){
        if($("input[name='uid']").val()=="" || $("input[name='uname']").val()==""){
            $("#showMsg").html("ID和用户名不能为空，请重新输入。");
            $("input[name='uid']").focus();
        }
        $("#resetForm").get(0).submit();
    }

</script>

</body>
</html>
