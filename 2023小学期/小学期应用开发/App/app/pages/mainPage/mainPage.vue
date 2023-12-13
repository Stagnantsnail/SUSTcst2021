<template>
	<view>
		<view class="top">
			<view class="top-bottom">
				<view class="title">活动 ACTIVTIY</view>
				<view class="search">
					<button size="mini" @click="query">搜索内容</button>
				</view>
			</view>
			
		</view>
		
		<!-- 主体 -->
		<view v-for="item in actList">
			<activity :actDetails="item"></activity>
		</view>
		
	</view> 
</template>

<script>
	import activity from "../../components/activity/activity.vue"
	import {queryAll} from "../../api/request.js"
	export default {
		components:{activity},
		onShow() {
			this.queryAll()
		},
		data() {
			return {
				//活动列表
				actList:[]
			}
		},
		methods: {
			query(){
				uni.navigateTo({
					url:"/pages/queryPage/queryPage"
				})
			},
			queryAll() {
				queryAll().then(resp=>{
					this.actList=resp.data.data
				})
			}

			
			
		}
	}
</script>


<style lang="scss" scoped>
	.top{
		background-color: #ffb010;
		padding: 10px 5px;
		.top-bottom{
			display: flex;
			justify-content: space-between;
			.title{
				margin: auto 0;
				font-size: 20px;
				color: black;
			}
			.search{

				button{
					color: #aaaaaa;
					width: 120px;
					border-radius: 95px;
				}
			}
			
		}
		
		
	}
	

</style>
