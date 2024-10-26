<template>
	<view>
		<view class="item" v-for="item in noticeList" @click="toNoticeDetail(item)">
			<view class="left">
				<text>通知</text>
			</view>
			<view class="right">
				<view class="top">
					<view class="title">{{noticeTypeFilter(item.type)}}</view>
					<view class="desc" v-if="item.state==1"></view>
				</view>
				<view class="bottom">
					<view class="a">
						<!-- <text>发布者:</text> -->
						<text style="font-size: 14px;color: green;">系统自动发布</text>
					</view>
					<view class="b">
						<text>{{item.createTime}}</text>
					</view>
				</view>
			</view>
		</view>
	</view>
</template>

<script>
	import {queryMyNotice,ofMe} from "../../api/request.js"
	import {noticeTypeFilter} from "../../utils/noticeTypeFilter.js"
	export default {
		onShow() {
			this.ofMe()
			
		},
		data() {
			return {
				noticeList:[],
				myData:{}
			}
		},
		methods: {
			/**
			 * 获取自己信息
			 */
			ofMe(){
				ofMe().then(resp=>{
					this.myData=resp.data.data
					this.queryMyNotice()
				}).catch(x=>{
					uni.navigateTo({
						url:"/pages/login/login"
					})
				})
			},
			queryMyNotice() {
				queryMyNotice(this.myData.userId).then(resp=>{
					this.noticeList=resp.data.data
					console.log(this.noticeList)
				})
			},
			noticeTypeFilter(type){
				return noticeTypeFilter(type)
			},
			toNoticeDetail(item){
				uni.navigateTo({
					url:"/pages/noticeDetail/noticeDetail?notice="+JSON.stringify(item)
				})
			}
		}
	}
</script>

<style scoped lang="scss">
	.item{
		display: flex;
		margin: 5px 5px;
		background-color: #FFFFFF;
		padding: 5px 5px;
		.left{
			display: flex;
			justify-content: center;
			align-items: center;
			width: 50px;
			height: 50px;
			background-color: #07a8ff;
			color: white;
		    border-radius: 10px;
			text{
				font-size: 20px;
				margin: auto auto;
			}
		}
		
		.right{
			margin-left: 10px;
			flex:1;
			display: flex;
			flex-direction: column;
			justify-content: space-between;
			
			.top{
				display: flex;
				justify-content: space-between;
				.title{
					font-size: 20px;
					color: orange;
				}
				.desc{
					width: 10px;
					height: 10px;
					border-radius: 50%;
					background-color: red;
					margin-right: 10px;
					margin-top: 5px;
				}
			}
			
			
			.bottom{
				display: flex;
				justify-content: space-between;
			}
		}
	}

</style>
