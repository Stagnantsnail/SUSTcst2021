t1 = []
t2 = []
cot = int(input("请输入一共有几个居民"))
for i in range(1,cot+1):
    e = int(input("请输入第"+"%d" % i+"个居民点的x坐标:"))
    t1.append(e)
    g = int(input("请输入第"+"%d" % i+"个居民点的y坐标:"))
    t2.append(g)
t1.sort()
print(t1)
t2.sort()
print(t2)
def middle(t,cot):
    if(cot % 2 != 0):
        t1 = t[cot // 2]
        a = t1
    else:
        a = (t[cot // 2] + t[(cot // 2)-1]) / 2
    return a
print("邮局x坐标:{}".format(middle(t1,cot)))
print("邮局y坐标:{}".format(middle(t2,cot)))	