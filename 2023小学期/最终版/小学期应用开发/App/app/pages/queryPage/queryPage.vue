<template>
	<view>
		<uni-search-bar @confirm="search" :focus="true" v-model="searchValue" @cancel="cancel" @clear="clear">
		</uni-search-bar>
		
		<view class="item" v-for="item in activityLists">
			<activity></activity>
		</view>
					
	</view>
</template>

<script>
	import activity from "../../components/activity/activity.vue"
	export default {
		components:{activity},
		data() {
			return {
				searchValue:'',
				activityLists:10
				
			}
		},
		methods: {
			/**
			 * 点击取消按钮
			*/
			cancel(){
				this.searchValue=''
				uni.reLaunch({
					url:"/pages/mainPage/mainPage"
				})
			},
			/**
			 * 点击搜索
			 */
			search(){
				
			},
			clear(){
				this.searchValue=''
			}
			
		}
	}
</script>

<style>

</style>
