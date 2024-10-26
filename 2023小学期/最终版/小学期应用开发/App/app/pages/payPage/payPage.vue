<template>
	<view>
		<!-- 待缴费 -->
		<view class="title">
			<view class="a"></view>
			<text class="content">待缴费</text>
			</view>
		<uni-table :stripe="true" border>
			<uni-tr>
				<uni-th align="center" width="80">需缴费</uni-th>
				<uni-th align="center" width="80">缴费状态</uni-th>
				<uni-th align="center" width="120px">说明</uni-th>
				<uni-th align="center">操作</uni-th>
			</uni-tr>
			<uni-tr v-for="item in waitingPayList">
				<uni-td align="center">{{item.price}}</uni-td>
				<uni-td align="center" style="color: red;">未缴费</uni-td>
				<uni-td align="center">{{item.notice}}</uni-td>
				<uni-td align="center">
					<text class="text" @click="pay(item.id)">缴费</text>
				</uni-td>
			</uni-tr>
			
		</uni-table>
		
		<!-- 已缴费 -->
		<view class="title">
			<view class="a"></view>
			<text class="content">已缴费</text>
		</view>
		<uni-table :stripe="true" border>
			<uni-tr>
				<uni-th align="center" width="80">需缴费</uni-th>
				<uni-th align="center" width="80">缴费状态</uni-th>
				<uni-th align="center">说明</uni-th>
			</uni-tr>
			<uni-tr v-for="item in finishedPayList">
				<uni-td align="center">{{item.price}}</uni-td>
				<uni-td align="center" style="color: green;">已缴费</uni-td>
				<uni-td align="center">{{item.notice}}</uni-td>
			</uni-tr>
			
		</uni-table>
	</view>
</template>

<script>
	import {queryFinishedPayment,queryWaitingPayment,pay} from "../../api/request.js"
	import {payStateFilter} from "../../utils/payStateFilter.js"
	export default {
		onLoad(data) {
			this.actId=data.actId
			this.userId=data.userId
			this.queryFinishedPayment()
			this.queryWaitingPayment()
		},
		data() {
			return {
				finishedPayList:[],
				waitingPayList:[],
				actId:undefined,
				userId:undefined
				
			}
		},
		methods: {
			pay(id){
				pay(id).then(resp=>{
					uni.showToast({
						icon:"success",
						title:"缴费成功"
					})
					this.queryFinishedPayment()
					this.queryWaitingPayment()
				})
				
			},
			queryFinishedPayment() {
				queryFinishedPayment({
					actId:this.actId,
					userId:this.userId
				}).then(resp=>{
					this.finishedPayList=resp.data.data
				})
			},
			queryWaitingPayment() {
				queryWaitingPayment({
					actId:this.actId,
					userId:this.userId
				}).then(resp=>{
					this.waitingPayList=resp.data.data
				})
			}
			
		}
	}
</script>

<style lang="scss" scoped>
	.title{
		margin-top: 20px;
		margin-bottom: 10px;
		width: 100%;
		display: flex;
		.a{
			width: 4px;
			background-color: orange;
			margin-left: 10px;
		}
		.content{
			margin-left: 10px;
		}
	}
	
	.text{
		color: blue;
	}

</style>
