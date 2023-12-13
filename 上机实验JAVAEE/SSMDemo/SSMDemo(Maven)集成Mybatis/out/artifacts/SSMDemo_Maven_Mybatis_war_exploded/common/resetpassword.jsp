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
                <div style="margin-bottom:10px">
                    原始密码
                </div>
            </td>
            <td width="70%">
                <div style="margin-bottom:10px">
                    <input class="easyui-passwordbox" id="password" name="password" prompt="原始密码" iconWidth="38"
                           style="height:30px;padding:12px" />
                </div>
            </td>
        </tr>
        <tr>
            <td width="30%">
                <div style="margin-bottom:10px">
                    新 密 码
                </div>
            </td>
            <td width="70%">
                <div style="margin-bottom:10px">
                    <input class="easyui-passwordbox" id="newpassword" name="newpassword" prompt=新密码" iconWidth="38"
                           style="height:30px;padding:12px" />
                </div>
            </td>
        </tr>
        <tr>
            <td width="30%">
                <div style="margin-bottom:10px">
                    确认密码
                </div>
            </td>
            <td width="70%">
                <div style="margin-bottom:10px">
                    <input class="easyui-passwordbox" id="repassword" name="repassword" prompt="确认密码" iconWidth="38"
                           style="height:30px;padding:12px" />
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
            title : '重置密码',
            backcolor:'#00f',
            iconCls : 'icon-lock',
            width : '420',
            height : '330',
            closable : false,
            minimizable : false,
            maximizable : false,
            resizable : false,
            modal : true,
            closed : false
            ,
            buttons : [ {
                text : '确定',
                iconCls : 'icon-ok',
                handler:function(){
                    doReset();
                }},
                {
                    text: '取消',
                    iconCls: 'icon-cancel',
                    handler: function () {
                        $("#login").dialog("close");
                    }

                } ]
        });

        $("#repassword").bind("blur",function(){
            //此处写你需要执行的代码,新密码二次输入一致
            isCheckCodeSuccess = true;
            if($("input[name='newpassword']").val()=="" || $("input[name='repassword']").val()==""){
                $("#showMsg").html("二次输入的密码不一致，请重新输入。");
                $("input[name='newpassword']").focus();
                isCheckCodeSuccess = false;
            }

        });

    });
    function doReset(){
        if($("input[name='password']").val()=="" || $("input[name='newpassword']").val()==""){
            $("#showMsg").html("密码不能为空，请重新输入。");
            $("input[name='password']").focus();
        }

        if(! isCheckCodeSuccess) {
            $("#showMsg").html("新密码错误，请重新输入。");
        }
        else
        {
            $("#resetpasswd").dialog("close");
            $("#resetForm").get(0).submit();
        }
    }

</script>

</body>
</html>
