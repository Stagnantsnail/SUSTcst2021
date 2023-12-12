from random import *
k = randint(0,100)
x = eval(input("请输入1到100之间的整数："))
while x != k:
    if(x > k):
        print("猜大了")
    else:
        print("猜小了")
    x = eval(input("请输入1到100之间的整数："))
print("猜对了")