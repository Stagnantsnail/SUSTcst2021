year, month, day = [int(x) for x in input().split()]
if year % 4 == 0 and year % 100 != 0 or year % 400 == 0:
    feb = 29
else:
    feb = 28
shijian = [0,31,feb,31,30,31,30,31,31,30,31,30,31]
daily = 0
for i in shijian[0:month]:
    daily = daily + i
    dijitian = daily + day
print("{}".format(dijitian))
    


