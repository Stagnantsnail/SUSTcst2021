# 使用说明

使用方法：

```
<template>
    <view class="">
    	<view class="" v-if="listData.length"></view>
    	<!-- 判断,无数据时展示 -->
    	<pages-empty v-else></pages-empty>
    </view>
</template>
<script>
	export default {
		data() {
			return {
				listData: []
			}
		},
	}
</script>
```

参数说明：

| 参数      | 说明                                                 |
| :-------- | ---------------------------------------------------- |
| tips      | 文字提示                                             |
| tipsColor | 文字提示的颜色                                       |
| bgColor   | 页面背景颜色                                         |
| status    | 图片的样式：empty空数据、power无权限、schedule无日程 |