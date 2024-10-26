<template>
	<view>
		<view class="top">{{noticeTypeFilter(notice.type)}}</view>
		<view class="content">{{notice.content}}</view>
		<view class="bottom">------{{notice.createTime}}</view>
	</view>
</template>

<script>
import {noticeTypeFilter} from "../../utils/noticeTypeFilter.js"
import {haveRead} from "../../api/request.js"
	export default {
		onLoad(data) {
			this.notice=JSON.parse(data.notice)
			console.log(this.notice)
			this.haveRead()
		},
		data() {
			return {
				notice:{}
			}
		},
		methods: {
			noticeTypeFilter(type){
				return noticeTypeFilter(type)
			},
			haveRead() {
				haveRead(this.notice.id)
			}
			
		}
	}
</script>


<style scoped lang="scss">
	.top{
		font-size: 24px;
		font-weight: 700;
		padding-left: 20px;
		padding-bottom: 10px;
		border-bottom: 2px solid #d3d3d3;
	}
	.content{
		margin-top: 10px;
		text-indent: 20px;
		font-size: 20px;
	}
	.bottom{
		margin-top: 30px;
		float: right;
	}
	

</style>
