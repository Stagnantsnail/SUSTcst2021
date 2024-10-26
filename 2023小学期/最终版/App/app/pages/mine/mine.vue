<template>
	<view>
		<view class="top">
			<view class="a">
				<view class="left">
					<image src="../../static/logo.png"></image>
				</view>
				<view class="right">
					{{myData.name}}
				</view>
			</view> 
			<view class="b" @click="off">退出登录</view>
		</view>
		<view class="main">
			<view class="title">
				<text>我的活动</text>
				</view>
			<view class="modules">
				<view class="item" @click="toDetail(0)">
					<view class="img">
							<image src="../../static/image/bmdsh.png"></image>	
					</view>
					<view class="name">报名待审核</view>
				</view>
				<view class="item" @click="toDetail(1)">
					<view class="img">
							<image src="../../static/image/wks.png"></image>	
					</view>
					<view class="name">未开始</view>
				</view>
				<view class="item" @click="toDetail(2)">
					<view class="img">
							<image src="../../static/image/yjs.png"></image>	
					</view>
					<view class="name">已结束</view>
				</view>
				<view class="item" @click="toDetail(3)">
					<view class="img">
							<image src="../../static/image/wcjd.png"></image>	
					</view>
					<view class="name">我创建的</view>
				</view>
				
				
			</view>
			<!-- 操作 -->
			<view class="title">
				<text>操作</text>
				</view>
			<view class="modules">
				<view class="item"  @click="toDetail(4)">
					<view class="img">
							<image src="../../static/image/shenhe.png"></image>	
					</view>
					<view class="name">活动审核</view>
				</view>
				<view class="item"  @click="toDetail(5)">
					<view class="img">
							<image src="../../static/image/jiaofei.png"></image>	
					</view>
					<view class="name">活动缴费</view>
				</view>
				<view class="item" @click="addAct">
					<view class="img">
							<image src="../../static/image/cjhd.png"></image>	
					</view>
					<view class="name">创建活动</view>
				</view>
				
				
				
			</view>
		</view>
	</view>
</template>

<script>
	import {ofMe,loginOff} from "../../api/request.js"
	export default {
		mounted() {
			this.ofMe()
		},
		data() {
			return {
				myData:{}
			}
		},
		methods: {
			toDetail(index){
				uni.navigateTo({
					url:`/pages/myActivityPage/myActivityPage?userId=${this.myData.userId}&index=${index}`
				})
			},
			/**
			 * 创建活动
			 */
			addAct(){
				uni.navigateTo({
					url:"/pages/addAct/addAct?userId="+this.myData.userId
				})
			},
			/**
			 * 获取自己信息
			 */
			ofMe(){
				ofMe().then(resp=>{
					this.myData=resp.data.data
				}).catch(x=>{
					uni.navigateTo({
						url:"/pages/login/login"
					})
				})
			},
			off(){
				uni.showModal({
					title:"提示",
					content:"确定退出登录?",
					success(e) {
						if(e.confirm){
							sessionStorage.removeItem("token")
							loginOff().then(resp=>{
								uni.navigateTo({
									url:"/pages/login/login"
								})
							})
						}
					}
					
				})
			}
			
		}
	}
</script>

<style lang="scss" scoped>
	.top{
		background-color: #ffb010;
		height: 120px;
		.a{
			display: flex;
			padding-top: 30px;
			margin-left: 30px;
			.left{
				width: 55px;
				height: 55px;
				border-radius: 50px;
				image{
					width: 100%;
					height: 100%;
					border-radius: 50%;
				}
			}
			
			.right{
				font-size: 20px;
				margin: auto 0;
				margin-left: 30px;
			}
		}
		.b{
			float: right;
			color: blue;
			font-size: 20px;
		}
		
	}
	
	.main{
		background: linear-gradient(#ffea00,1%, #f7f7f7);
		.title{
			padding-top: 20px;
			padding-left: 5px;
			width: 120px;
			font-size: 20px;
			color: orange;
			

			
		}
		.modules{
			display: flex;
			flex-flow: wrap;
			
			.item{
				width: 25%;
				.img{
					width: 40px;
					height: 40px;
					margin: 15px auto;
					image{
						width: 100%;
						height: 100%;
					}
				}
				
				.name{
					text-align: center;
				}
				
			}
		}
	}

</style>
