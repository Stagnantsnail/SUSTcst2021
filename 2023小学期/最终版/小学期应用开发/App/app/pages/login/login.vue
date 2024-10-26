<template>
	<view>
		<view class="title">请登录</view>
		<view class="login">
			<view class="item">
				<view class="left">用户名</view>
				<view class="right">
					<input placeholder="请输入用户名" v-model="login.username"/>
				</view>
			</view>
			<view class="item">
				<view class="left">密码</view>
				<view class="right">
					<input placeholder="请输入密码" type="password" v-model="login.password"/>
				</view>
			</view>
			<view class="item">
				<view class="left">验证码</view>
				<view class="right">
					<view class="a"><input placeholder="请输入验证码" v-model="login.captcha"/></view>
					<view class="b">
						<image @click="changePicture" :src="captchaPictureData"></image>
					</view>

				</view>
				
			</view>
			<view class="loginButton">
				<button type="primary" @click="loginButton">登录</button>
			</view>
			
			<view class="bottom">
				<view class="register" @click="register">
					注册
				</view>
				<view class="getPassword" @click="getPassword">
					忘记密码
				</view>
			</view>
		</view>
	</view>
</template>

<script>
import {getCaptcha,login} from "../../api/request.js"
	export default {
		mounted() {
			this.getCaptcha()
		},
		data() {
			return {
				captchaPictureData:'',
				login:{
					username:undefined,
					password:undefined,
					captcha:undefined
				}
			};
		},
		methods:{
			//获取验证码
			getCaptcha(){
				getCaptcha().then(resp=>{
				this.captchaPictureData=resp.data.data
			})
			},
			changePicture(){
				this.getCaptcha()
			},
			loginButton(){
				//将token清楚
				sessionStorage.removeItem("token")
				login(this.login).then(resp=>{
					console.log(resp.data)
					if(resp.data.code==200){
						//登录成功
						//存储token
						sessionStorage.setItem("token",resp.data.data);
						uni.showToast({
							icon:"success",
							title:"登录成功"
						})
						//跳转
						setTimeout(x=>{
							uni.reLaunch({
								url:"/pages/mainPage/mainPage"
							})
						},1500)
						
					}else{
						
						//登录失败
						uni.showToast({
							icon:"error",
							title:`${resp.data.msg}`
						})
					}
				})
			},
			register(){
				uni.navigateTo({
					url:"/pages/register/register"
				})
			},
			getPassword(){
				uni.showToast({
					icon:"none",
					title:"功能建设中"
				})
			}
		}
	}
</script>

<style>
	
		input {
			width: 200px;
			border-radius: 5rpx;
			box-shadow:0 0 2rpx #000;
			height: 100%;
		}
		
	
	
	
</style>
<style lang="scss" scoped>
	.title{
		width: 100%;
		text-align: center;
		font-size: 50px;
		color: orange;
		font-weight: 700;	
		
	}
	
	.login{
		margin: 10px 20px;
		font-size: 25px;
		.item{
			margin-top: 10px;
			display: flex;
			.left{
				width: 80px;
			}
			.right{
				margin-left: 10px;
				display: flex;
				flex: 1;
				.a{
					input{
						width: 120px;
					}
				}
				.b{
					flex: 1;
					margin-left: 20px;
					image{
						width: 100px;
						height: 100%;
					}
				}
			}
		}
		
		.loginButton{
			margin-top: 20px;
		}
		
		.bottom{
			display: flex;
			justify-content: space-between;
			font-size: 16px;
			color: blue;
			margin-top: 10px;
			.register{
				cursor: pointer;
			}
			.getPassword{
				cursor: pointer;
			}
		}
	}

</style>
