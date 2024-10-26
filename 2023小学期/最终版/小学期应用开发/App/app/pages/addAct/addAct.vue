<template>
	<view>
		<view class="item">
			<view class="left">活动名称:</view>
			<view class="right">
				<input v-model="addActivity.actName" placeholder="请输入活动名称"/>
			</view>
		</view>
		<view class="item">
			<view class="left">是否有报名人数限制:</view>
			<view class="right">
				<radio-group  @change="choose">
					<radio value="0">无限制</radio>
					<radio value="1">有限制</radio>
				</radio-group>
			</view>
		</view>
		<view class="item" v-if="isLimited=='1'">
			<view class="left">最多报名人数:</view>
			<view class="right">
				<input v-model="addActivity.maxCount" placeholder="请输入最多报名人数"/>
			</view>
		</view>
		<view class="item-a">
			<view class="left">活动报名时间:</view>
			<view class="right">
				<uni-datetime-picker v-model="addActivity.rTimeRange" type="datetimerange" rangeSeparator="至" />
			</view>
		</view>
		
	
		<view class="item-a">
			<view class="left">活动时间:</view>
			<view class="right">
				<uni-datetime-picker v-model="addActivity.TimeRange" type="datetimerange" rangeSeparator="至" />
			</view>
		</view>
		
		<view class="item">
			<view class="left">活动地点:</view>
			<view class="right">
				<input v-model="addActivity.place" placeholder="请输入活动地点"/>
			</view>
		</view>
		<view class="item">
			<view class="left">活动费用:</view>
			<view class="right">
				<input v-model="addActivity.price" placeholder="请输入活动大致费用"/>
			</view>
		</view>
		<view class="item-a">
			<view class="left">活动须知:</view>
			<view class="right">
				<textarea placeholder="请输入活动须知" v-model="addActivity.actNotice"></textarea>
			</view>
		</view>
		<view class="bottom">
				<button type="primary" @click="add">创建</button>
		</view>
	</view>
</template>

<script>
	import {add,ofMe} from "../../api/request.js"
	export default {
		onLoad(data) {
			this.addActivity.createId=data.userId
		},
	
		data() {
			return {
				addActivity:{
					actName:undefined,
					maxCount:undefined,
					TimeRange:undefined,
					rTimeRange:undefined,
					createId:undefined,
					place:undefined,
					price:undefined,
					actNotice:undefined
				},
				isLimited:undefined
					
			};
		},
		
		methods:{
			choose(val){
				this.isLimited=val.detail.value
			},
			add(){
				if(this.isLimited=='0'){
					this.addActivity.maxCount=0
				}
				
				add({
					...this.addActivity,
					actStartTime:this.addActivity.TimeRange[0],
					actEndTime:this.addActivity.TimeRange[1],
					rStartTime:this.addActivity.rTimeRange[0],
					rEndTime:this.addActivity.rTimeRange[1]
				}).then(resp=>{
					if(resp.data.code==200){
						uni.showToast({
							title:"创建成功",
						
						})
						setTimeout(x=>{
							uni.reLaunch({
								url:"/pages/mine/mine"
							})
						},1500)
						
						
					}
				})
			},
			
			
		}
	}
</script>
<style>
	input {
		width: 230px;
		border-radius: 5rpx;
		box-shadow:0 0 2rpx #000;
	}
	
	/* textarea{
		border-radius: 5rpx;
		box-shadow:0 0 2rpx #000;
	} */
</style>
<style lang="scss" scoped>
	.item{
		margin: 10px 10px;
		display:flex;
		justify-content: space-between;
	}
	
	.item-a{
		margin: 10px 10px;
		.right{
			margin-top: 10px;
		}
	}
	.bottom{
		width: 100%;
		position: fixed;
		bottom: 0;
	}

</style>
