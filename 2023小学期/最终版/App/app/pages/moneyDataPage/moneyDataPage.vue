<template>
	<view>
		<uni-popup  ref="popup" type="center" :background-color="'#FFFFFF'">
			<view class="item">
				<view class="left">追加金额</view>
				<view class="right">
					<input placeholder="请输入" v-model="newPayment.price"/>
				</view>
			</view>
			<view class="item">
				<view class="left">说明</view>
				<view class="right">
					<textarea placeholder="请输入" v-model="newPayment.notice"></textarea>
				</view>
			</view>
			<view class="item">
				<button type="primary" @click="cancle">取消</button>
				<button type="primary" @click="comfirm">确定</button>
			</view>
			
		</uni-popup>
		<uni-table :stripe="true" border>
			<uni-tr>
				<uni-th align="center" width="100">姓名</uni-th>
				<uni-th align="center" width="80">需缴费</uni-th>
				<uni-th align="center" width="80">缴费状态</uni-th>
				<uni-th align="center">说明</uni-th>
			</uni-tr>
			<uni-tr v-for="item in moneyList">
				<uni-td align="center">{{item.name}}</uni-td>
				<uni-td align="center">{{item.price}}</uni-td>
				<uni-td align="center" :class="item.state==0?'green':'red'">{{payStateFilter(item.state)}}</uni-td>
				<uni-td align="center">{{item.notice}}</uni-td>
			</uni-tr>
			
		</uni-table>
		
		<view class="buttom">
			<button class="button" type="primary" size="mini" style="background-color: green;" @click="remindPayment">提醒缴费</button>
			<button class="button" type="primary" size="mini" @click="addPayment">追加缴费</button>
		</view>
	</view>
</template>

<script>
	import {queryAllPaymentData,addPayment,remindPayment} from "../../api/request.js"
	import {payStateFilter} from "../../utils/payStateFilter.js"
	export default {
		onLoad(data) {
			this.actId=data.actId
			this.userId=data.userId
			this.queryAllPaymentData()
			
		},
		data() {
			return {
				moneyList:[1,1,1],
				userId:undefined,
				actId:undefined,
				newPayment:{
					price:undefined,
					notice:undefined
				}
				
			}
		},
		methods: {
			queryAllPaymentData() {
				queryAllPaymentData({
					userId:this.userId,
					actId:this.actId
				}).then(resp=>{
					this.moneyList=resp.data.data
				})
			},
			payStateFilter(payState){
				return payStateFilter(payState)
			},
			addPayment(){
				this.newPayment={
					price:undefined,
					notice:undefined
				}
				this.$refs.popup.open()
			},
			cancle(){
				this.$refs.popup.close()
			},
			comfirm(){
				if(this.newPayment.price==undefined || this.newPayment.price<=0){
					uni.showToast({
						icon:"none",
						title:"请输入正确的金额"
					})
					return
				}
				addPayment({
					userId:this.userId,
					actId:this.actId,
					...this.newPayment
				}).then(resp=>{
					uni.showToast({
						icon:"success",
						title:"追加缴费成功"
					})
					this.queryAllPaymentData()
					setTimeout(x=>{
						this.cancle()
					},1500)
				})
			},
			remindPayment(){
				remindPayment({
					actId:this.actId,
					userId:this.userId
				}).then(resp=>{
					uni.showToast({
						icon:"none",
						title:"提醒缴费成功"
					})
				})
			}
			
			
		}
	}
</script>
<style>
	input {
		width: 180px;
		border-radius: 5rpx;
		box-shadow:0 0 2rpx #000;
		height: 100%;
	}
	
	textarea{
		width: 180px;
		border-radius: 5rpx;
		box-shadow:0 0 2rpx #000;
	}
</style>

<style lang="scss" scoped>
	.item{
		margin: 20px 20px;
		display: flex;
		.left{
			min-width: 80px;
		}
		.right{
			margin-left: 20px;
		}
	}
	.buttom{
		margin-top: 20px;
		display: flex;
		justify-content: space-around;
		
		
		}
		
	.popup{
		width: 100px;
	}
	
	.red{
		color: red;
	}
	
	.green{
		color: green;
	}
		
	

</style>
