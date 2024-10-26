export function registerStateFilter(state){
	if(state==-1){
		return "申请参加"
	}else if(state==0){
		return "已加入"
	}else if(state==1){
		return "被拒绝"
	}else if(state==2){
		return "审核中"
	}
	
}