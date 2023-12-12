import pandas as pd
import numpy as np
import matplotlib.pyplot as plt
#fo = open("total.csv", 'r', encording='utf-8')
'''
plt.rcParams['font.sans-serif'] = 'simhei'
plt.rcParams['axes.unicode_minus'] = False

data = pd.read_csv("total.csv")
data = np.array(data)
print(data)


plt.plot(data[:,0],data[:,2],'-*')
plt.xlabel("圆饼图")
plt.show()
'''
gdp = {"年份":['2018年','2017年','2016年','2015年','2014年','2013年'],
"数值":[896915.6,820099.5,737074.0,683390.5,642097.6,588141.2]
}
plt.figure(figsize=(8, 8)) #调节图形大小
labels = gdp["年份"]
sizes = gdp["数值"]
colors = ['red', 'yellowgreen', 'lightskyblue', 'yellow'] #每块颜色定义
plt.pie(sizes,
labels = labels,
colors = colors,
autopct = '%3.2f%%', #数值保留固定小数位
shadow = False, #无阴影设置
startangle = 90, #逆时针起始角度设置
pctdistance = 0.6) #数值距圆心半径倍数距离
plt.axis('equal')
plt.rcParams['font.sans-serif']=['SimHei']
plt.show()

