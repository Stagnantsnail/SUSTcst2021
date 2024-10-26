import axios from "axios"

//添加请求拦截器
axios.interceptors.request.use(function (config){
	//获取token
	let token=sessionStorage.getItem("token")
	//将token添加到请求头
	if(token!=null){
		config.headers["token"]=token
		return config
	}
	return config
})

//添加响应拦截器
axios.interceptors.response.use(resp=>{
	if(resp.data.code==401){
		uni.showToast({
			icon:"none",
			title:"登录超时，请重新登录"
		})
		setTimeout(x=>{
			uni.navigateTo({
				url:"/pages/login/login"
			})
		},1500)

	}
	return resp
})




//新增活动
export function add(data){
	return axios({
		url:"/web/ActivityListController/add",
		method:"post",
		data:data
	})
}

//获取验证码图片
export function getCaptcha(){
	return axios({
				url:"/web/userController/picture",
				method:"get"
			})
}

//登录
export function login(data){
	return axios({
				url:"/web/userController/login",
				method:"post",
				data:data
			})
}
//注册
export function register(data){
	return axios({
				url:"/web/userController/register",
				method:"post",
				data:data
			})
}
//获取登录信息
export function ofMe(){
	return axios({
				url:"/web/userController/ofMe",
				method:"get",
				
			})
}
//查询所有活动·
export function queryAll(){
	return axios({
				url:"/web/ActivityListController/queryAll",
				method:"get",	
			})
}
//查询团长名称
export function queryCreateName(id){
	return axios({
				url:"/web/userController/queryCreateName/"+id,
				method:"get"	
			})
}
//查询报名人数
export function queryRegisterNum(id){
	return axios({
				url:"/web/activityRegisterController/queryRegisterNum/"+id,
				method:"get"	
			})
}
//查询自己报名状态
export function queryRegisterState(params){
	return axios({
				url:"/web/activityRegisterController/queryRegisterState",
				method:"get",
				params:params
			})
}
//报名活动
export function registerActivity(params){
	return axios({
				url:"/web/activityRegisterController/registerActivity",
				method:"get",
				params:params
			})
}
//截止报名并收取团费
export function collectMoney(id){
	return axios({
				url:"/web/paymentController/collectMoney/"+id,
				method:"get",
			})
}
//查询报名人
export function queryRegisterPeople(id){
	return axios({
				url:"/web/activityRegisterController/queryRegisterPeople/"+id,
				method:"get",
			})
}
//是否同意加入
export function isAgree(params){
	return axios({
				url:"/web/activityRegisterController/isAgree",
				method:"get",
				params:params
			})
}
//退出登录
export function loginOff(){
	return axios({
				url:"/web/userController/loginOff",
				method:"get"
				
			})
}
//根据id查询活动
export function queryActById(id){
	return axios({
				url:"/web/ActivityListController/queryActById/"+id,
				method:"get"
				
			})
}
//查询个人所有缴费信息
export function queryAllPaymentData(params){
	return axios({
				url:"/web/paymentController/queryAllPaymentData",
				method:"get",
				params:params
				
			})
}
//查询个人所有缴费信息
export function addPayment(data){
	return axios({
				url:"/web/paymentController/addPayment",
				method:"post",
				data:data
				
			})
}
//查询个人所有已缴费信息
export function queryFinishedPayment(params){
	return axios({
				url:"/web/paymentController/queryFinishedPayment",
				method:"get",
				params:params
			})
}
//查询个人所有待缴费信息
export function queryWaitingPayment(params){
	return axios({
				url:"/web/paymentController/queryWaitingPayment",
				method:"get",
				params:params
			})
}
//缴费
export function pay(id){
	return axios({
				url:"/web/paymentController/pay/"+id,
				method:"get",
				
			})
}
//查询我的活动-报名待审核
export function queryWaitingHandle(id){
	return axios({
				url:"/web/activityRegisterController/queryWaitingHandle/"+id,
				method:"get",
				
			})
}
//查询我的活动-未开始
export function queryWaitingStart(id){
	return axios({
				url:"/web/activityRegisterController/queryWaitingStart/"+id,
				method:"get",
				
			})
}
//查询我的活动-已结束
export function queryEndAct(id){
	return axios({
				url:"/web/activityRegisterController/queryEndAct/"+id,
				method:"get",
				
			})
}
//查询我的活动-我创建的
export function queryMyCreated(id){
	return axios({
				url:"/web/activityRegisterController/queryMyCreated/"+id,
				method:"get",
				
			})
}
//查询还有成员需要我审核的活动
export function queryNeedingHandle(id){
	return axios({
				url:"/web/ActivityListController/queryNeedingHandle/"+id,
				method:"get",
				
			})
}
//查询还有需要我缴费的活动
export function queryNeedingpay(id){
	return axios({
				url:"/web/ActivityListController/queryNeedingpay/"+id,
				method:"get",
				
			})
}
//查询我的消息
export function queryMyNotice(id){
	return axios({
				url:"/web/noticeController/queryMyNotice/"+id,
				method:"get",
			})
}
//已读消息
export function haveRead(id){
	return axios({
				url:"/web/noticeController/haveRead/"+id,
				method:"get",
			})
}
//导出所有账单至excel
export function exportAllPayment(id){
	return axios({
				url:"/web/paymentController/export/"+id,
				method:"get",
				responseType: 'blob'
			})
}
//提醒缴费
export function remindPayment(params){
	return axios({
				url:"/web/paymentController/remindPayment",
				method:"get",
				params:params
			})
}

