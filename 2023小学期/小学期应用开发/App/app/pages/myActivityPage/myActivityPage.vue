<template>
	<view>
		<!-- 主体 -->
		<view v-for="item in actList">
			<activity :actDetails="item"></activity>
		</view>
		<xw-empty :is-show="actList.length==0" text="暂无相关活动" textColor="#777777"></xw-empty>

	</view>
</template>

<script>
	import xwEmpty from '@/components/xw-empty/xw-empty';
	import activity from "../../components/activity/activity.vue"
	import {queryWaitingHandle,queryEndAct,queryMyCreated,queryWaitingStart,
	queryNeedingHandle,queryNeedingpay} from "../../api/request.js"
	export default {
		onLoad(data) {
			console.log(data)
			this.userId=data.userId
			var index=data.index
			if(index==0){
				this.queryWaitingHandle()
			}else if(index==1){
				this.queryWaitingStart()
			}else if(index==2){
				this.queryEndAct()
			}else if(index==3){
				this.queryMyCreated()
			}else if(index==4){
				this.queryNeedingHandle()
			}else if(index==5){
				this.queryNeedingpay()
			}
		},
		data() {
			return {
				userId:undefined,
				actList:[]
			};
		},
		methods:{
			//查询报名待审核的活动
			queryWaitingHandle() {
				queryWaitingHandle(this.userId).then(resp=>{
					this.actList=resp.data.data
				})
			},
			//查询未开始的活动
			queryWaitingStart() {
				queryWaitingStart(this.userId).then(resp=>{
					this.actList=resp.data.data
				})
				
			},
			//查询已结束的活动
			queryEndAct() {
				queryEndAct(this.userId).then(resp=>{
					this.actList=resp.data.data
				})
			},
			
			//查询我创建的活动
			queryMyCreated() {
				queryMyCreated(this.userId).then(resp=>{
					this.actList=resp.data.data
				})
			},
			//查询还有成员需要我审核的活动
			queryNeedingHandle() {
				queryNeedingHandle(this.userId).then(resp=>{
					this.actList=resp.data.data
				})
			},
			//查询还有需要我缴费的活动
			queryNeedingpay() {
				queryNeedingpay(this.userId).then(resp=>{
					this.actList=resp.data.data
				})
			}
			
		}
	}
</script>

<style lang="scss">

</style>
