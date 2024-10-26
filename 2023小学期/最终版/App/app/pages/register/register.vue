<template>
	<view>
		<view class="item">
			<view class="left">用户名</view>
			<view class="right">
				<input type="text" v-model="data.username"  placeholder="请输入用户名"/>
			</view>
		</view>
		<view class="item">
			<view class="left">密码</view>
			<view class="right">
				<input type="password" v-model="data.password" placeholder="请输入密码"/>
			</view>
		</view>
		<view class="item">
			<view class="left">重复密码</view>
			<view class="right">
				<input type="password" v-model="passwordRepeat" @blur="check" placeholder="请再次输入密码"/>
			</view>
			<view class="label" :class="isSame?'success':'fail'"></view>
		</view>
		<view class="item">
			<view class="left">手机号</view>
			<view class="right">
				<input type="text" v-model="data.phone" placeholder="请输入手机号"/>
			</view>
		</view>
		<view class="item">
			<view class="left">姓名</view>
			<view class="right">
				<input type="text" v-model="data.name" placeholder="请输入姓名"/>
			</view>
		</view>
		<view class="bottom">
			<button type="primary" @click="register">注册</button>
		</view>
	</view>
</template>

<script>
	import {register} from "../../api/request.js"
	export default {
		mounted() {
		},
		data() {
			return {
				isSame:true,
				passwordRepeat:undefined,
				data:{
					username:undefined,
					password:undefined,
					phone:undefined,
					name:undefined
					
				}
				
			}
		},
		methods: {
			register(){
				register(this.data).then(resp=>{
					if(resp.data.code==200){
						uni.showToast({
							icon:"success",
							title:"注册成功"
						})
						setTimeout(x=>{
							uni.navigateTo({
								url:"/pages/login/login"
							})
						},1500)
					}else{
						uni.showToast({
							icon:"error",
							title:`${resp.data.msg}`
						})
					}
				})
			},
			check(){
				if(this.data.password==this.passwordRepeat){
					this.isSame=true
				}else{
					this.isSame=false
				}
			},
			// /**
			//  * 匹配手机号
			//  * @param {Object} phone
			//  */
			// checkPhone(phone){
			// 	let reg=/^1[3456789]\d{9}$/
			// 	return reg.test(phone)
			// },
			// /**
			//  * 匹配固定电话
			//  * @param {Object} phone
			//  */
			// checkPhone(phone){
			// 	let reg=/0\d{2,3}-[1-9]\d{6,7}/
			// 	return reg.test(phone)
			// },
			
			// checkSelf(self,birthday){
			// 	let reg=/^\d{17}[1-9Xx]/
			// 	if(!reg.test(self)){
			// 		return false
			// 	}
			// 	 var s = birthday.replaceAll("-","");
				 
			// 	if(self.substring(6,14)!=s){
			// 		return false
			// 	}
			// 	var sum=0
			// 	let list=[7,9,10,5,8,4,2,1,6,3,7,9,10,5,8,4,2]
			// 	//对应的数
			// 	let list2=["1","0","X","9","8","7","6","5","4","3","2"]
			// 	for(var i=0;i<list.length;i++){
			// 		sum=sum+parseInt(self[i])*list[i]
			// 	}
				
			// 	var last=sum%11
			// 	if(list2[last]!=self[17]){
			// 		return false
			// 	}
			// 	return true
			// }
			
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
	.item{
		font-size: 20px;
		margin: 20px 30px;
		margin-top: 10px;
		display: flex;
		
		.left{
			width: 80px;
		}
		.right{
			margin-left: 10px;
			display: flex;
			flex: 1;
			}
			
			.label{
				width: 10px;
				height: 10px;
				border-radius: 50%;
				margin: auto 0;
				
			}
			.fail{
				background-color: red;
			}
			.success{
				background-color: green;
			}
		}
		
		.bottom{
			margin-top: 40px;
		}

</style>
