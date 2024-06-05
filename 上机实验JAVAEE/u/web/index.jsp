<%--
  Created by IntelliJ IDEA.
  User: tyz
  Date: 2023/3/8
  Time: 13:11
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
  <head>
    <title>商品管理系统</title>
    <script src="lib/js/vue.js"></script>

    <link rel="stylesheet" href="lib/css/index.css">
    <!-- 引入组件库 -->
    <script src="lib/js/index.js"></script>

  </head>
  <body>
  <div id='div'>
    <el-container style=" border: 1px solid #eee">
      <el-aside width="200px" style="background-color: rgb(238, 241, 246)">
        <el-row class="tac" style="width: 200px;height: 100%;">
          <el-col style="width: 200px;height: 100%;">
            <el-menu
                    default-active="2"
                    class="el-menu-vertical-demo"
                    @open="handleOpen"
                    @close="handleClose"
                    background-color="#545c64"
                    text-color="#fff"
                    active-text-color="#ffd04b"
                    style="width: 100%;height: 100%;">
              <el-submenu index="1">
                <template slot="title">
                  <i class="el-icon-location"></i>
                  <span>导航一</span>
                </template>
                <el-menu-item-group>
                  <template slot="title">分组一</template>
                  <el-menu-item index="1-1">选项1</el-menu-item>
                  <el-menu-item index="1-2">选项2</el-menu-item>
                </el-menu-item-group>
                <el-menu-item-group title="分组2">
                  <el-menu-item index="1-3">选项3</el-menu-item>
                </el-menu-item-group>
                <el-submenu index="1-4">
                  <template slot="title">选项4</template>
                  <el-menu-item index="1-4-1">选项1</el-menu-item>
                </el-submenu>
              </el-submenu>
              <el-menu-item index="2">
                <i class="el-icon-menu"></i>
                <span slot="title">导航二</span>
              </el-menu-item>
              <el-menu-item index="3" disabled>
                <i class="el-icon-document"></i>
                <span slot="title">导航三</span>
              </el-menu-item>
              <el-menu-item index="4">
                <i class="el-icon-setting"></i>
                <span slot="title">导航四</span>
              </el-menu-item>
            </el-menu>
          </el-col>
        </el-row>
      </el-aside>

      <el-container>
        <!-- 页面头部 -->
        <el-header height="70 px">

          <el-row :gutter="20">
            <el-col :span="4">
              <div class="grid-content bg-purple">
                商品类别 <select class="select" v-model="type" style="width: 90px;">
                <option value="学习用品">学习用品</option>
                <option value="日用品">日用品</option>
                <option value="电子产品">电子产品</option>
              </select>
              </div>
            </el-col>
            <el-col :span="4">
              <div class="grid-content bg-purple">
                商品名称 <select class="select" v-model="productsName" style="width: 90px;">
                <option value="笔记本">笔记本</option>
                <option value="小刀">小刀</option>
                <option value="本子">本子</option>
              </select>
              </div>
            </el-col>
            <br/>
            <el-button type="primary" icon="el-icon-search" @click.native="queryByButton" class="button">搜索</el-button>
          </el-row>
        </el-header>
        <!-- 主体部分 -->
        <el-main>
          <el-container>
            <!-- 头部 -->
            <el-header height="40px">
              <el-button icon="el-icon-plus" class="button" style="float: left;" @click.native="addButton">新增</el-button>
              <el-button icon="el-icon-plus" class="button" style="float: left;">导出</el-button>
            </el-header>
            <!-- 主体 -->
            <el-main>

              <el-dialog :visible.sync="dialogFormVisible" width="700" style="height: 750px;">
                <!-- 表单数据 -->
                <form action="./addOrUpdateServlet" method="post">
                  <table style="text-align: right;width: 600px;line-height: 30px">
                    <tr>
                      <td>
                        <input type="text" name="id" v-model="Datas.id" style="display: none">
                      </td>
                    </tr>
                    <tr>
                      <td>
                        商品名称
                        <input type="text" name="goodsName" v-model="Datas.goodsName">
                      </td>
                      <td>
                        商品类别
                        <select name="type" v-model="Datas.type">
                          <option value="学习用品">学习用品</option>
                          <option value="电子产品">电子产品</option>
                          <option value="日用品">日用品</option>
                        </select>
                      </td>
                    </tr>
                    <tr>
                      <td>
                        产地
                        <input type="text" name="createPlace" v-model="Datas.createPlace">
                      </td>
                      <td>
                        价格
                        <input type="text" name="price" v-model="Datas.price">
                      </td>
                    </tr>
                    <tr>
                      <td>
                        生产日期
                        <input type="text" name="createTime" v-model="Datas.createTime">
                      </td>
                      <td>
                        生产商
                        <input type="text" name="producer" v-model="Datas.producer">
                      </td>
                    </tr>
                    <tr>
                      <td>
                        <input type="text" name="style" v-model="style" style="display: none">
                      </td>
                    </tr>



                  </table>



                <div slot="footer" class="dialog-footer">
                  <button @click="dialogFormVisible=false">取 消</button>
                  <button type="submit">提交</button>
                </div>
                </form>

              </el-dialog>
              <!-- 表格数据 -->
              <el-table

                      :data="tableData"
                      border
                      style="width: 100%;line-height: 20px;"
                      height="410">
                <el-table-column
                        fixed
                        prop="id"
                        label="序号"
                        width="150">
                </el-table-column>

                <el-table-column
                        prop="goodsName"
                        label="商品名称"
                        width="150">
                </el-table-column>
                <el-table-column
                        prop="type"
                        label="商品类型"
                        width="150">
                </el-table-column>

                <el-table-column
                        prop="createPlace"
                        label="产地"
                        width="150">
                </el-table-column>
                <el-table-column
                        prop="price"
                        label="价格"
                        width="150">
                </el-table-column>

                <el-table-column
                        prop="createTime"
                        label="生产时间"
                        width="120">
                </el-table-column>
                <el-table-column
                        prop="producer"
                        label="供应商"
                        width="150">
                </el-table-column>
                <el-table-column
                        fixed="right"
                        label="操作"
                        width="100">
                  <template slot-scope="scope">
                    <el-button  type="text" size="small" @click="open(scope.row)">删除</el-button>
                    <el-button type="text" size="small" @click="change(scope.row)">编辑</el-button>
                  </template>
                </el-table-column>

                </el-table-column>
              </el-table>
              <!-- 分页 -->
              <div class="block">
                <el-pagination
                        @size-change="handleSizeChange"
                        @current-change="handleCurrentChange"
                        :current-page="currentPage"
                        :page-sizes="[5,10,15,20]"
                        :page-size="pageSize"
                        layout="total, sizes, prev, pager, next, jumper"
                        :total="total"
                        >
                </el-pagination>
              </div>
            </el-main>
          </el-container>

        </el-main>
      </el-container>
    </el-container>
  </div>
  <script src="https://unpkg.com/axios/dist/axios.min.js"></script>
  <script type="module">

    var vm = new Vue({
      el: "#div",
      data() {

        return {
          dialogFormVisible:false,
          tableData:[],
          type:undefined,
          productsName:undefined,
          currentPage:1,
          pageSize:5,
          total:0,
          Datas:{
            id:0,
            goodsName:"",
            price:"",
            createTime:"",
            createPlace:"",
            producer:"",
            type:""
          },
          style:0,


        }
      },
      methods: {

        queryByButton(type,currentPage,pageSize,productsName){
          if(currentPage==undefined||pageSize==undefined){
            this.currentPage=1
            console.log(1)
            axios.get("http://localhost:8080/u_war_exploded/query",{params:{type:this.type,currentPage:1,pageSize:this.pageSize,productsName:this.productsName}}).then(
                    resp=>{
                      console.log(resp.data)
                      this.total=resp.data.total;
                      var data=new Array();
                      resp.data.tableData.forEach(x=>{
                        data.push(JSON.parse(x))
                      })
                      this.tableData=data
                      console.log(this.tableData)
                    },
                    e=>{
                      console.log(e)
                    }
            )
          }else {
            axios.get("http://localhost:8080/u_war_exploded/query", {
              params: {
                type: this.type,
                currentPage: currentPage,
                pageSize: pageSize,
                productsName:this.productsName
              }
            }).then(
                    resp => {
                      console.log(resp.data)
                      this.total = resp.data.total;
                      var data = new Array();
                      resp.data.tableData.forEach(x => {
                        data.push(JSON.parse(x))
                      })
                      this.tableData = data
                      console.log(this.tableData)
                    },
                    e => {
                      console.log(e)
                    }
            )
          }
        // window.location.href="/u_war_exploded/query?type="+this.type+"&currentPage="+this.currentPage+"&pageSize="+this.pageSize;
        },
        //每页页码改变
        handleSizeChange(val){
          <%--console.log(`每页 ${val} 条`);--%>
          <%--window.location.href="/u_war_exploded/query?type="+this.type+"&currentPage="+this.currentPage+"&pageSize="+val;--%>
          this.pageSize=val
          console.log(val)

          this.queryByButton(this.type,this.currentPage,val,this.productsName);
          },
        //当前页变化
        handleCurrentChange(val){
          <%--console.log(`当前页: ${val}`);--%>
          <%--window.location.href="/u_war_exploded/query?type="+this.type+"&currentPage="+val+"&pageSize="+this.pageSize;--%>
          this.currentPage=val

          this.queryByButton(this.type,val,this.pageSize,this.productsName);
          },
        addButton(){
          this.Datas={
            id:0,
            goodsName:"",
            price:"",
            createTime:"",
            createPlace:"",
            producer:"",
            type:""
          }
          this.dialogFormVisible=true
          this.style=0

        },

        change(row) {
          this.Datas=row
          this.dialogFormVisible=true
          this.style=1

        },
        open(row){

          this.$confirm('此操作将永久删除该文件, 是否继续?', '提示', {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning'
          }).then(() => {
            this.$message({
              type: 'success',
              message: '删除成功!'
            });
            window.location.href="/u_war_exploded/delete?id="+row.id
          }).catch(() => {
            this.$message({
              type: 'info',
              message: '已取消删除'
            });
          });
        }
      },

      mounted(){
        <%--let mes = '${sessionScope.tableData}';--%>
        <%--let total = '${sessionScope.total}';--%>
        <%--if(mes!=''){--%>
        <%--  console.log(JSON.parse(mes))--%>
        <%--  this.tableData=JSON.parse(mes)--%>
        <%--}--%>
        <%--if(total!=''){--%>
        <%--  this.total=parseInt(total)--%>
        <%--}--%>

      },

    });
  </script>

  </body>

  <style>
    .el-header {
      background-color: #B3C0D1;
      color: #333;
      line-height: 60px;
    }

    .el-aside {
      color: #333;
    }
    html{
      margin: 0;
      height: 100%;
    }
  </style>
</html>
