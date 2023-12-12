import statistics

cot = int(input("请输入一共有几个居民: "))
t1 = [int(input(f"请输入第{i}个居民点的x坐标: ")) for i in range(1, cot + 1)]
t2 = [int(input(f"请输入第{i}个居民点的y坐标: ")) for i in range(1, cot + 1)]

t1_med = statistics.median(t1)
t2_med = statistics.median(t2)

print(f"邮局x坐标: {t1_med}")
print(f"邮局y坐标: {t2_med}")