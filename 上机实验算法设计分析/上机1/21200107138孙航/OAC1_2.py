import random
import time

n = int(input("请输入需要排序的数组长度："))
l = []
for i in range(n):
    l.append(random.randint(0,999))#随机产生0-999内的数字
    
start = time.perf_counter()#时间开始结点

def heapify(arr, n, i): 
    largest = i  
    l = 2 * i + 1 
    r = 2 * i + 2 
    if l < n and arr[i] < arr[l]: 
        largest = l 
    if r < n and arr[largest] < arr[r]: 
        largest = r 
    if largest != i: 
        arr[i],arr[largest] = arr[largest],arr[i]
        heapify(arr, n, largest) 
  
def heapSort(arr): 
    n = len(arr) 
    for i in range(n, -1, -1): 
        heapify(arr, n, i) 
    for i in range(n-1, 0, -1): 
        arr[i], arr[0] = arr[0], arr[i]
        heapify(arr, i, 0) 
  
    print("经过堆排序后的数组为：")
    heapSort(l)
    
 
print (l)
end =  time.perf_counter()#时间结束结点
print('堆排序运行时间 %s 秒'%(end-start))
