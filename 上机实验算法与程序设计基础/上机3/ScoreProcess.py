n = eval(input("请输入你的成绩"))
if 0 <= n < 60:
    print("不及格")
elif 60 <= n < 70:
    print("及格")
elif 70 <= n <80:
    print("中")
elif 80 <= n <90:
    print("良")
elif 90 <= n <= 100:
    print("优")
else:
    print("输入错误")
