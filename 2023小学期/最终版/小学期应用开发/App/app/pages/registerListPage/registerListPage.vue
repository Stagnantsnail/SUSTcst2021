<template>
	<view>
		<view class="table">
			<uni-table :border="true" :stripe="true">
				<uni-tr>
					<uni-th align="center" width="80px">姓名</uni-th>
					<uni-th align="center" width="120px">报名时间</uni-th>
					<uni-th align="center" width="80px">状态</uni-th>
					<uni-th align="center">操作</uni-th>
				</uni-tr>
				<uni-tr v-for="item in registerList">
					<uni-td align="center">{{item.name}}</uni-td>
					<uni-td align="center">{{item.rTime}}</uni-td>
					<uni-td align="center">{{registerStateFilter(item.state)}}</uni-td>
					<uni-td align="center">
						<view class="operate" v-if="item.state==2">
							<text  type="primary" @click="isAgree(item.userId,0)">同意</text>
							<text  type="primary" @click="isAgree(item.userId,1)">不同意</text>
						</view>
						<view class="operate" v-if="activityDetail.state==1 && item.state==0" @click="lookMoney(activityDetail.actId,item.userId)">
							查看缴费信息
						</view>
					</uni-td>
				</uni-tr>
			</uni-table>
		</view>
		
	</view>
</template>

<script>
	import {queryRegisterPeople,isAgree,queryActById} from "../../api/request.js"
	import {registerStateFilter} from "../../utils/registerStateFilter.js"
	export default {
		onLoad(data) {
			this.actId=data.actId
			this.queryRegisterPeople()
			this.queryActById()
		},
		data() {
			return {
				registerList:[],
				actId:undefined,
				activityDetail:{}
				
			};
		},
		methods:{
			queryRegisterPeople(){
				queryRegisterPeople(this.actId).then(resp=>{
					this.registerList=resp.data.data
				})
			},
			registerStateFilter(state) {
				return registerStateFilter(state)
			},
			isAgree(userId,state){
				isAgree({
					actId:this.actId,
					userId:userId,
					state:state
				})
				this.queryRegisterPeople()
			},
			lookMoney(actId,userId){
				uni.navigateTo({
					url:`/pages/moneyDataPage/moneyDataPage?actId=${actId}&userId=${userId}`
				})
			},
			queryActById() {
				queryActById(this.actId).then(resp=>{
					this.activityDetail=resp.data.data
				})
			}
			
		}
	}
</script>

<style lang="scss" scoped>
	
	.table{
		
		.operate{
			display: flex;
			justify-content: space-around;
			font-size: 14px;
			color: blue;
			cursor: pointer;
		}
	}

</style>
