<template>
	<view>
		<view class="container" @click="toDetail">
			<view class="left">
				<image src="../../static/logo.png"></image>
			</view>
			<view class="right">
				<view class="title">{{actDetails.actName}}</view>
				<view class="detail">
					<view class="peopleNumber" v-if="actDetails.maxCount==0">
						<text class="count-title">不限人数</text>
						</view>
					<view class="peopleNumber" v-else>
						<text class="count-title">可报名</text>
						<text class="count">{{actDetails.maxCount}} 人</text>
					</view>
					
					<view class="time">{{timeFormatter(actDetails.rStartTime)+"~"+timeFormatter(actDetails.rEndTime)}}</view>
				</view>
			</view>
			
		</view>
	</view>
</template>

<script>
	import {timeFormatter} from "../../utils/timeFormatter.js"
	export default {
		name:"activity",
		props:["actDetails"],
		mounted() {
			
		},
		data() {
			return {
				
			}
		},
		methods: {
			toDetail(){
				uni.navigateTo({
					url:"/pages/activityDetail/activityDetail?activityDetail="+JSON.stringify(this.actDetails)
				})
			},
			timeFormatter(time){
				return timeFormatter(time)
			}
			
		}
	}
</script>
<style>
	page{
		/* background-color: #FFFFFF; */
	}
</style>

<style lang="scss" scoped>
	.container{
		background-color: #FFFFFF;
		margin: 5px 5px;
		padding: 5px 5px;
		display: flex;
		.left{
			width: 80px;
			height: 80px;
			image{
				width: 100%;
				height: 100%;
			}
		}
		.right{
			margin-left: 10px;
			flex: 1;
			display: flex;
			flex-direction: column;
			justify-content: space-between;
			.title{
				font-weight: $uni-font-weight;
			}
			.detail{
				font-size: $uni-font-size-base;
				display: flex;
				justify-content: space-between;
				.count-title{
					color: #ffa810;
				}
				.count{
					margin-left: 10px;
					color: #c7c7c7;
				}
				.time{
					text-align: right;
				}
			}
		}
	}

</style>
