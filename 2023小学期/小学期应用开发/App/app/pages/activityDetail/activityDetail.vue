<template>
	<view>
		<uni-card :title="activityDetail.actName"  :sub-title="activityDetail.maxCount==0?'不限人数':`可参与人数:${activityDetail.maxCount} 已报名:${registerPeople}`" :thumbnail="image" >
			<view class="card-main">
				<view class="time">
					<view class="item">
						<view class="left">
							<view class="left-a">
								<image src="../../static/image/time.png"></image>
							</view>
							<text class="time-title">报名时间</text>
						</view>
						<view class="right">
							{{activityDetail.rStartTime+"~"+activityDetail.rEndTime}}
						</view>
					</view>
					<view class="item">
						<view class="left">
							<view class="left-a">
								<image src="../../static/image/time.png"></image>
							</view>
							<text class="time-title">活动时间</text>
						</view>
						<view class="right">
							{{activityDetail.actStartTime+"~"+activityDetail.actEndTime}}
						</view>
					</view>
				</view>
				
				<view class="place">
					<view class="left">
						<view class="left-a">
							<image src="../../static/image/dingwei.png"></image>
						</view>
						<text class="time-title">活动地址</text>
					</view>
					<view class="right">
						{{activityDetail.place}}
					</view>
				</view>
			</view>
		</uni-card>
		
		<!-- 活动信息 -->
		<uni-card title="活动信息">
			<view class="main">
				<view class="item">
					<view class="left">活动费用:</view>
					<view class="right">{{activityDetail.price}}</view>
				</view>
				<view class="item">
					<view class="left">团长名称:</view>
					<view class="right">{{createData.name}}</view>
				</view>
				<view class="item">
					<view class="left">团长电话:</view>
					<view class="right">{{createData.phone}}</view>
				</view>
				<view class="item">
					<view class="left">活动须知:</view>
					<view class="right">{{activityDetail.actNotice}}</view>
				</view>
				
			</view>
		</uni-card>
		
		<view class="bottom" v-if="myData.userId!=createData.userId">
			<button type="primary" @click="apply" :disabled="registerState!=-1">{{registerStateFilter(registerState)}}</button>
			<button v-if="registerState==0 && activityDetail.state==1" type="primary" @click="pay" style="background-color: green;">支付费用</button>
		</view>
		<view class="bottom2" v-else>
			<button type="primary" v-if="activityDetail.state==1" disabled>已开始收费</button>
			<button type="primary" v-else @click="collectMoney">开始收费</button>
			<button type="primary" v-if="activityDetail.state==1" @click="exportAllPayment"
			style="background-color: green;">导出账单</button>
			<button type="primary" @click="lookRegister">查看报名表</button>
		</view>
	</view>
	
</template>

<script>
	import {queryCreateName,queryRegisterNum,ofMe,
	queryRegisterState,collectMoney,registerActivity,queryActById,exportAllPayment} from "../../api/request.js"
	import {registerStateFilter} from "../../utils/registerStateFilter.js"
	export default {
		onLoad(activityDetail) {
			//查询是否登录
			this.ofMe()
			//已登陆
			this.activityDetail=JSON.parse(activityDetail.activityDetail)
			this.queryCreateName(this.activityDetail.createId)
			this.queryRegisterNum(this.activityDetail.actId)
			
		},
		data() {
			return {
				activityDetail:{},
				createData:{},
				registerPeople:undefined,
				myData:{},
				registerState:undefined
					
			}
		},
		methods: {
			/**
			 * 获取自己信息
			 */
			ofMe(){
				ofMe().then(resp=>{
					this.myData=resp.data.data
					//查询自己报名状态
					this.queryRegisterState(
					{"actId":this.activityDetail.actId,
					"userId":this.myData.userId}
					)
				}).catch(x=>{
					uni.navigateTo({
						url:"/pages/login/login"
					})
				})
			},
			queryRegisterState(obj){
				queryRegisterState(obj).then(resp=>{
					//未报名
					if(resp.data.data==null){
						this.registerState=-1
					}else{
						this.registerState=resp.data.data.state
					}
				})
			},
			//报名状态过滤器
			registerStateFilter(state) {
				return registerStateFilter(state)
			},
			/**
			 * 根据id查询活动
			 */
			queryActById() {
				queryActById(this.activityDetail.actId).then(resp=>{
					this.activityDetail=resp.data.data
				})
			},
			/**
			 * 点击申请按钮
			 */
			apply(){
				let that=this
				//报名
				uni.showModal({
					title:"提示",
					content:"确定报名？",
					success(e) {
						if(e.confirm){
							registerActivity({
								actId:that.activityDetail.actId,
								userId:that.myData.userId
							}).then(resp=>{
								if(resp.data.code==200){
									uni.showToast({
										icon:"success",
										title:`报名成功`
									})
									//查询自己报名状态
									that.queryRegisterState(
									{"actId":this.activityDetail.actId,
									"userId":this.myData.userId}
									)
									
									that.queryRegisterNum()
									
									
								}else{
									uni.showToast({
										icon:"none",
										title:`${resp.data.msg}`
									})
								}
								
								
							})
						}
					}
				})
				
				
				
			},
			queryCreateName(id){
				queryCreateName(id).then(resp=>[
					this.createData=resp.data.data
				])
			},
			queryRegisterNum(id) {
				queryRegisterNum(id).then(resp=>{
					this.registerPeople=resp.data.data
				})
			},
			collectMoney(){
				let that=this
				uni.showModal({
					title:"提示",
					content:"确定开始收费？这将会截止报名",
					success(res) {
						if(res.confirm){
							collectMoney(that.activityDetail.actId).then(resp=>{
								if(resp.data.code==200){
									uni.showToast({
										icon:"none",
										title:"已截止报名，开始征收团费"
									})
								}
								that.queryActById()
							})
						}
					}
				})
			},
			lookRegister(){
				uni.navigateTo({
					url:"/pages/registerListPage/registerListPage?actId="+this.activityDetail.actId
				})
			},
			pay(){
				uni.navigateTo({
					url:`/pages/payPage/payPage?actId=${this.activityDetail.actId}&userId=${this.myData.userId}`
				})
			},
			exportAllPayment(){
				exportAllPayment(this.activityDetail.actId).then(res=>{
					console.log(res)
							  const url = window.URL.createObjectURL(new Blob([res.data]));
							  	  const link = document.createElement('a');
							  	  link.style.display = 'none';
							  	  link.href = url;
							  	  link.setAttribute('download', '活动账单.xlsx');
							  	  document.body.appendChild(link);
							  	  link.click();
							  	  document.body.removeChild(link);

				})
			}
		}
	}
</script>

<style lang="scss" scoped>
	.card-main{
		.time{
			border-bottom: 1px solid #eaeaea;
			.item{
				display: flex;
				.left{
					width: 120px;
					display: flex;
					.left-a{
						width: 20px;
						height: 20px;
						image{
							width: 100%;
							height: 100%;
						}
					}
					.time-title{
						margin-left: 5px;
						color: grey;
						
					}
					
				}
				
				
			}
		}
		.place{
			
			
				display: flex;
				margin-top: 5px;
				.left{
					width: 120px;
					display: flex;
					.left-a{
						width: 20px;
						height: 20px;
						image{
							width: 100%;
							height: 100%;
						}
					}
					.time-title{
						margin-left: 5px;
						color: grey;
						
					}
					
				}
		}
		
		
	}
	
	.main{
		.item{
			display: flex;
			.left{
				width: 120px;
			}
		}
	}
	
	.bottom{
		display: flex;
		justify-content: space-around;
	}
	.bottom2{
		display: flex;
		justify-content: space-around;
		margin-top: auto;
	}
	

</style>
