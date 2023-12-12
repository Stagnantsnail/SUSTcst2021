YEAR, MONTH, DAY = [int(X) for X in input().split()]
if YEAR % 4 == 0 and YEAR % 100 != 0 or YEAR % 400 == 0:
    FEB = 29
else:
    FEB = 28
SHIJIAN = [0,31,FEB,31,30,31,30,31,31,30,31,30,31]
DAILY = 0
for I in SHIJIAN[0:MONTH]:
    DAILY = DAILY + I
    DIJITIAN = DAILY + DAY
print("{}".format(DIJITIAN))
    


