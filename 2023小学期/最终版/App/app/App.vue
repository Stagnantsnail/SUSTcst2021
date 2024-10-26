<script>
	import config from "config.js"
	export default {
		
		methods:{
			initConfig() {
			  this.globalData.config = config
			}
			
		}
	}
</script>



<style>
	/*每个页面公共css */
	page{
		background-color: #f7f7f7;
	}
	input {
		width: 200px;
		border-radius: 5rpx;
		box-shadow:0 0 2rpx #000;
		height: 100%;
	}
</style>
