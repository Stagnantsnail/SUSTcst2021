import random
import time

n = int(input("请输入需要排序的数组长度："))
l = []
for i in range(n):
    l.append(random.randint(0,999))#随机产生0-999内的数字
    
start = time.perf_counter()#时间开始结点

    #冒泡排序
def BubbleSort(arr):
    n = len(arr)
    for i in range(n):
        for j in range(0, n-i-1):
            if arr[j] > arr[j+1] :
                arr[j], arr[j+1] = arr[j+1], arr[j]


print("经过冒泡排序后的数组为：")
BubbleSort(l)
print (l)
end =  time.perf_counter()

print('冒泡排序运行时间 %s 秒'%(end-start))

