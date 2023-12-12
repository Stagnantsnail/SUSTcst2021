import math
a, b, c =[float(x)for x in input("请输入一元二次方程ax2+bx+c=0中的a, b, c以空格隔开:").split()]
delta = lambda a, b, c: b**2 - 4*a*c
d = delta(a, b, c)
if d > 0:
    def m():
        x1 = (-b + math.sqrt(d))/(2*a)
        x2 = (-b - math.sqrt(d))/(2*a)
        print("x1="+str(x1)+", x2="+str(x2))
    m()
elif d == 0:
    def n():
        x1 = -b/(2*a)
        x2 = x1
        print("x1=x2="+str(x1))
    n()
else:
    print("无实数解")