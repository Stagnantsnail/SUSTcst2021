<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>

<html xmlns="http://www.w3.org/1999/xhtml">
<head >
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
    <title>JavaEE开发技术基础</title>

    <link rel="stylesheet" type="text/css" href="./js/easyui/themes/default/easyui.css">
    <link rel="stylesheet" type="text/css" href="./js/easyui/themes/icon.css">
    <link rel="stylesheet" type="text/css" href="./js/easyui/demo/demo.css">

    <script type="text/javascript" src="./js/easyui/locale/easyui-lang-zh_CN.js"></script>

    <script type="text/javascript" src="./js/easyui/jquery.min.js"></script>
    <script type="text/javascript" src="./js/easyui/jquery.easyui.min.js"></script>

	<script type="text/javascript" src="./js/common/common.js"></script>
    <link rel="stylesheet" type="text/css" href="./css/icon.css">
	<link rel="stylesheet" type="text/css" href="./css/admin.css">

</head>
 <body class="easyui-layout" data-options="fit:true,scroll:'no'">
	
	<!--布局中的北，系统logo、标题、用户登录信息或登录状态 -->
      <!--布局中的北-->
      <div region="north" split="true" scroll="no"  border="false" style="overflow: hidden; height: 100px;
         #7f99be repeat-x center 50%;       line-height: 20px;color: #fff; font-family: Verdana, 楷体,黑体;  background: #2596ea;" >        
	
	<span style="float:right; padding-top:30px;padding-right:30px;" class="head">
				<span style="padding-left:100px; font-size: 50px; ">JavaEE开发技术基础</span>				
                    &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        <c:if test="${User.userName == null  }">
        <a href="./common/login.jsp" id="login2">
            <span style="color:red; font-weight:bold; font-size: 15px;">请登录</span></a>
        </c:if>
        <c:if test="${User.userName != null  }">
            &nbsp;您好&nbsp;${User.userName}&nbsp;&nbsp;
            <a href="./userController/logout" id="logOut">安全退出</a>
        </c:if>
    </span>

    </div>

	<!--布局中的西，导航菜单部分-->
    <div data-options="region:'west',split:true,title:'后台管理功能菜单' " style="width: 170px;">

		<div class="easyui-accordion" data-options="fit:true,border:false"
             style="display: <%= (session.getAttribute("User")==null ) ? "none": "block" %>">
            <div title="项目管理" data-options="selected:true" style="padding: 10px;">
                <div style="margin: 5px">
                    <ul id="tree" class="tree easyui-tree" data-options="animate:true,lines:true ">
                        <li data-options="iconCls:'icon-lock_add' ">
                            <span >项目基本信息设置</span>
                            <ul>
                                <li data-options="iconCls:'icon-group_add' ">
								<div data-options="title:'项目创建'" />
                                    <a href="javascript:openTab('项目创建','./admin/customers.jsp','icon-lock_open') "><span>项目创建</span></a>
                                </li>
                                <li data-options="iconCls:'icon-group_edit'">
                                    <a href="javascript:openTab('项目维护','SystemServlet?method=toAdminPersonalView') "><span>项目维护</span></a>
                                </li>
                            </ul>
                        </li>
                        <li data-options="state:'closed',iconCls:'icon-joystick'">
                            <span>系统设置</span>
                            <ul>
                                <li data-options="iconCls:'icon-joystick_add'">
									<a href="javascript:openTab('数据库配置','SystemServlet?method=toAdminPersonalView') "><span>数据库配置</span></a>
                                </li>
                            </ul>
                        </li>
                    </ul>
                </div>
            </div>
            <div title="会员管理" style="padding: 10px;" >
                <div style="margin: 5px">
                    <ul class="tree easyui-tree" data-options="animate:true,lines:true">
                        <li data-options="iconCls:'icon-group'">
                            <span>会员管理</span>
                            <ul>
                                <li data-options="iconCls:'icon-group_add'">
                                    <a href="javascript:openTab('新增会员','./common/register.jsp') "><span>新增会员</span></a>
                                </li>
                                <li data-options="iconCls:'icon-group_edit'">
                                    <a href="javascript:openTab('会员信息浏览','./admin/usersview.jsp') "><span>会员信息浏览</span></a>
                                </li>
								<li data-options="iconCls:'icon-lock_edit'">
                                    <a href="javascript:openTab('重置密码','./admin/resetpassword.jsp') "><span>重置密码</span></a>
                                </li>
                            </ul>
                        </li>
                        <li data-options="state:'closed',iconCls:'icon-joystick'">
                            <span>个人资料</span>
                            <ul>
                                <li data-options="iconCls:'icon-joystick_add'">
                                    <a href="javascript:openTab('个人资料维护','./common/editpersonal.jsp') "><span>个人资料维护</span></a>
                                </li>
								<li data-options="iconCls:'icon-lock_edit'">
                                    <a href="javascript:openTab('修改密码','./common/resetpassword.jsp') "><span>修改密码</span></a>
                                </li>
                            </ul>
                        </li>
                    </ul>
                </div>
            </div>
            <div title="联系我们" style="padding: 10px">
				<ul class="tree easyui-tree" data-options="animate:true,lines:true">
                            <li data-options="iconCls:'icon-joystick_add'">
                                  <a href="javascript:openTab('联系我们','SystemServlet?method=toAdminPersonalView', 'icon-add') "><span>联系我们</span></a>
                            </li>
				</ul>
                
            </div>
        </div>		

    </div>
    
	<!--布局中的南，版权、通信联系方式等-->
    <div data-options="region:'south',border:false" style="height: 23px;">
        <div class="footer">CS2018, USTS. 版权所有®.</div>

        <center>
            Copyright &copy; 2010-2020 YSL.All Rights Reserved.<br>
            访问人数：${totalcount}&nbsp;&nbsp;在线人数：${accesscount}
        </center>
    </div>

	<!--布局中的中，内容呈现部分-->
    <div data-options="region:'center'"> 
		<div id="tabs" class="easyui-tabs" data-options="tools:'#tab-tools',fit:true,border:false" >
            <div title="主页" data-options="iconCls:'icon-house'" style="padding: 10px;">

                ${User.userName}
                <center><h2>主页</h2></center>						
				<iframe scrolling="auto" frameborder="0" src="./common/refresh.jsp" style="width:100%;height:100%;" ></iframe>
            </div>
        </div>
    </div>

    <div id="login" class="easyui-window" title="请先登录"
         data-options="modal:true,closed:false,iconCls:'Lockgo',minimizable:false"
         style="width:400px;padding:20px 70px 20px 70px;">
        <form id="loginForm" action="./userController/login" method="post">
            <input type="hidden" name="method" value="Login" />
            <div style="text-align: center;color: red;" id="showMsg"></div>

            <table>
                <tr>
                    <td width="20%">
                        <div style="margin-bottom:10px">
                            用户名
                        </div>
                    </td>
                    <td width="80%">
                        <div style="margin-bottom:10px">
                            <input class="easyui-textbox" type="text" id="userName" name="userName" style="height:30px;padding:12px"
                                   data-options="prompt:'用户名',iconCls:'icon-man',iconWidth:38" />
                        </div>
                    </td>
                </tr>
                <tr>
                    <td width="20%">
                        <div style="margin-bottom:10px">
                            密　码
                        </div>
                    </td>
                    <td width="80%">
                        <div style="margin-bottom:10px">
                            <input class="easyui-passwordbox" id="password" name="password" prompt="登录密码" iconWidth="38"
                                   style="height:30px;padding:12px" />
                        </div>
                    </td>
                </tr>
                <tr>
                    <td width="20%">
                        <div style="margin-bottom:10px">
                            验证码
                        </div>
                    </td>
                    <td width="80%">
                        <div style="margin-bottom:20px">
                            <input class="easyui-validatebox textbox" type="text" id="logyzm"
                                   style="width:40%;height:30px;padding:12px; font-size: 18px"
                                   data-options="prompt:'验证码'"  />

                            <span>
                        <img  id="imgCheckCode" style=" margin:1px ; vertical-align:middle; height:26px;width: 60px"
                              src="./getValidateCode" title="看不清,点击刷新" onclick="changeCheckCode();return false;"/>
                    <img  id="checkIconOK"   style="margin:0px ; vertical-align:middle; width:15px;"
                          src=""/>
                    </span>
                            <!--<img  id="checkIconCancel" -->
                            <!--style="width: 8px; "   src="../css/icons/cancel.png"/>-->

                        </div>
                    </td>
                </tr>
                <tr>
                    <td width="20%">

                    </td>
                    <td width="80%">
                        <div style="margin-bottom:20px">
                            <input type="checkbox" checked="checked" id="logrem"/>
                            <span>记住密码</span>
                        </div>
                    </td>
                </tr>
                <!--<tr>-->
                <!--<td colspan="2">-->
                <!--<div>-->
                <!--<a href="javascript:;" onclick="doLogin()" class="easyui-linkbutton" data-options="iconCls:'icon-ok'" style="padding:5px 0px;width:100%;">-->
                <!--<span style="font-size:14px;">登录</span>-->
                <!--</a>-->
                <!--</div>-->
                <!--</td>-->
                <!--</tr>-->
            </table>
        </form>
    </div>

<script type="text/javascript">
  $(function () {
    /*树形菜单点击处理*/
    $("#tree").tree({
	//url : 'treeData.json',
	lines : true,
	onClick : function (node) {
	    if (node.attributes) {
		openTab(node.text, node.attributes.url);
	    }
	}
    });
      $("#login").dialog({
          title : '用户登录',
          backcolor:'#00f',
          iconCls : 'icon-lock',
          width : '420',
          height : '330',
          closable : false,
          minimizable : false,
          maximizable : false,
          resizable : false,
          modal : true,
          closed : <%= (session.getAttribute("User")==null ) ? false: true %>
          ,
          buttons : [ {
              text : '登录',
              iconCls : 'icon-ok',
              handler:function(){
                  doLogin();
              }},
              {
                  text: '取消',
                  iconCls: 'icon-cancel',
                  handler: function () {
                      $("#login").dialog("close");
                  }

              } ]
      } );

      $("#logyzm").bind("blur",function(){
          //此处写你需要执行的代码
          isCheckCodeSuccess = false;
          checkCode();
      });

      $("#logyzm").bind("focus",function(){
          //此处写你需要执行的代码
          checkCodeClear();
      });

  });

  var isCheckCodeSuccess = false;     // 设置验证成功标志
  function doLogin(){
      if($("input[name='userName']").val()=="" || $("input[name='passWord']").val()==""){
          $("#showMsg").html("用户名或密码为空，请输入");
          $("input[name='userName']").focus();
      }
      if(! isCheckCodeSuccess) {
          $("#showMsg").html("验证码错误，请重新输入。");
      }
      else
      {
          $("#login").dialog("close");
          $("#loginForm").get(0).submit();
      }
  }

  function changeCheckCode() {
      var timestamp = new Date().getTime();
      var path = "./getValidateCode?date=";
      $("#imgCheckCode").attr("src", path + timestamp);
  }

  function checkCode() 	 {
      $.ajax({
          url: './checkCode',
          type: "POST",
          dataType: "json",
          data:  {
              logyzm:$("#logyzm").val()
          },  //将表单序列化$("#logyzm").serialize(),
          dataType: "json",               //  响应数据格式
          beforeSend: function(){
              isCheckCodeSuccess = false;     // 设置验证成功标志
          },
          success: function (data) {
              //data = eval('(' + data + ')');      //将一个json字符串解析成js对象
              //ajax方式直接将后台的json字符串转换为json对象，即这里的data已经是json对象，不需要转换
              if (data.Success) {
                  isCheckCodeSuccess = true;     // 设置验证成功标志--成功:true.
                  $("#checkIconOK").attr("src", "./css/icons/ok.png");
              }
              else {
                  $("#checkIconOK").attr("src", "./css/icons/cancel.png");
              }
          },
          error:function(){
              alert('验证码校验请求失败!');
          }
      })
  }

  function checkCodeClear() 	 {
      $("#checkIconOK").attr("src", "");
      //$("#logyzm").textbox("setValue","");
  }
  
</script>

 </body>
</html>

