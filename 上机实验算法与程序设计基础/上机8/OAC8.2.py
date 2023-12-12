import matplotlib.pyplot as plt
import numpy as np
import matplotlib
p = open("total.csv", "r", encoding='utf-8')
ls = []
for line in p:
    line = line.replace("\n", "")
    ls.append(line.split(","))
p.close()

name_list = ls[0][1:]
name_list.reverse()
num_list1 = ls[1][1:]
num_list1.reverse()
num_list2 = ls[2][1:]
num_list2.reverse()
num_list3 = ls[3][1:]
num_list3.reverse()
num_list4 = ls[4][1:]
num_list4.reverse()
num_list5 = ls[5][1:]
num_list5.reverse()

num_list1 = np.array(num_list1)
num_list1 = num_list1.astype(np.float64).tolist()
num_list2 = np.array(num_list2)
num_list2 = num_list2.astype(np.float64).tolist()
num_list3 = np.array(num_list3)
num_list3 = num_list3.astype(np.float64).tolist()
num_list4 = np.array(num_list4)
num_list4 = num_list4.astype(np.float64).tolist()
num_list5 = np.array(num_list5)
num_list5 = num_list5.astype(np.float64).tolist()

matplotlib.rcParams['font.sans-serif'] = ['KaiTi']

y = [2013, 2014, 2015, 2016, 2017, 2018]

plt.barh(y, num_list1, height=-0.2, align="edge",
         color="orangered", label="国民总收入(亿元)")
plt.barh(y, num_list2, height=-0.1, align="edge",
         color="lightskyblue", label="国内生产总值(亿元)")
plt.barh(y, num_list3, height=0.3, align="edge",
         color="orchid", label="第一产业增加值(亿元)")
plt.barh(y, num_list4, height=0.2, align="edge",
         color="green", label="第二产业增加值(亿元)")
plt.barh(y, num_list5, height=0.1, align="edge",
         color="dodgerblue", label="第三产业增加值(亿元)")
plt.show()
