<%--
  Created by IntelliJ IDEA.
  User: tyz
  Date: 2023/4/20
  Time: 16:26
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>登录</title>
    <script src="https://cdn.jsdelivr.net/npm/vue@2/dist/vue.js"></script>

    <!-- 引入样式 -->
    <link rel="stylesheet" href="https://unpkg.com/element-ui/lib/theme-chalk/index.css">
    <!-- 引入组件库 -->
    <script src="https://unpkg.com/element-ui/lib/index.js"></script>
</head>
<body>
<div id="div">
    <div class="title">这是一个商品信息管理系统</div>
    <el-card class="box-card">
        <div class="card-title">
            登录
        </div>
        <div class="item">
            <span class="item-name">用户名</span>
            <span>
                <input type="text" v-model="username" placeholder="请输入"/>
            </span>
        </div>
        <div class="item">
            <span class="item-name">密码</span>
            <span>
                <input type="password" v-model="password" placeholder="请输入"/>
            </span>
        </div>
        <el-popover
                placement="top"
                title="提示"
                width="200"
                trigger="manual"
                content="用户名或密码错误"
                v-model="visible">
            <el-button slot="reference"  class="button" @click="login" style="margin: 10px 90px">登录</el-button>
        </el-popover>



    </el-card>
</div>

<%--<div>--%>
<%--    <div class="item">--%>
<%--        用户名--%>
<%--        <input type="text" v-model="username"/>--%>
<%--    </div>--%>
<%--    <div class="item">--%>
<%--        密码--%>
<%--        <input type="password" v-model="password"/>--%>
<%--    </div>--%>
<%--    <el-popover--%>
<%--            placement="bottom"--%>
<%--            width="200"--%>
<%--            trigger="manual"--%>
<%--            content="用户名或密码错误"--%>
<%--            v-model="visible">--%>
<%--        <button slot="reference" @click="login">登录</button>--%>
<%--    </el-popover>--%>


<%--</div>--%>
<script src="https://unpkg.com/axios/dist/axios.min.js"></script>
<script type="module">
    new Vue({
        el:"#div",
        data(){
            return{
                username:"",
                password:"",
                visible:false

            }
        },
        methods:{
            login(){
                axios({
                    url:"http://localhost:8080/u3_war/login",
                    method: "post",
                    data:{username:this.username,password:this.password}})
                .then(res=>{
                    console.log(res)
                    if(res.data=="200"){
                        location.href="http://localhost:8080/u3_war/successLogin"

                    }else {
                        this.visible=true
                        setTimeout(()=>{
                            this.visible=false
                        },1500)

                    }

                },err=>{

                })
            }

        }
    })



</script>

<style>
    /*body{*/
    /*    background-color: #a0cfff;*/
    /*}*/
    .title{
        text-align: center;
        font-weight: 700;
        font-size: 50px;

    }
    .card-title{
        margin: auto auto;
        width: 100%;
        text-align: center;
        font-weight: 700;
        font-size: 20px;
    }
    .item{
        margin: auto auto;
        height: 50px;
    }
    .item-name{
        width: 100px;
        min-width: 200px;
    }


    .button{
        margin:10px auto;
    }
    .box-card {
        width: 300px;
        display: flex;
        flex-direction: column;
        align-items: center;
        margin: 200px auto;


    }

</style>

</body>
</html>
