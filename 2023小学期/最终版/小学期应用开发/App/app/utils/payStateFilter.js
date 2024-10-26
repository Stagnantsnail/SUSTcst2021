export function payStateFilter(payState){
	if(payState==0){
		return "已缴费"
	}else if(payState==1){
		return "未缴费"
	}
	
}